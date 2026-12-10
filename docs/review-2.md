# Review 2 - Project foundation, data and interface

## Project structure

Recipely separates the web, business and data layers so contributors can work on one area without mixing responsibilities.

```text
src/main/java/com/recipely/
  model/       Domain entities, roles, inheritance and interfaces
  repository/  SQLite JDBC connections, schema creation and data access
  service/     Validation, authentication and business rules
  web/         Servlets, session handling and authorization filter
src/main/webapp/
  WEB-INF/views/  JSP screens
  assets/         Responsive CSS
src/test/java/  JUnit tests
```

## Database design and JDBC connectivity

SQLite stores the application data in `data/recipely.db`. `DatabaseManager` loads the JDBC driver, creates the local data folder, opens connections and enables foreign-key enforcement. `DatabaseInitializer` creates the schema and seeds safe demonstration data when the application starts.

```mermaid
erDiagram
  USERS ||--o{ RECIPES : submits
  USERS ||--o{ REVIEWS : writes
  RECIPES ||--o{ REVIEWS : receives

  USERS {
    integer id PK
    text email UK
    text role
  }
  RECIPES {
    integer id PK
    integer contributor_id FK
    text title
    text status
  }
  REVIEWS {
    integer id PK
    integer recipe_id FK
    integer user_id FK
    integer rating
  }
```

Prepared statements protect user input in repository operations. The database stores one review per user and recipe pair and limits ratings to values from 1 to 5.

## User interface and responsive design

The JSP interface uses a consistent recipe-focused palette, readable typography and role-aware navigation. Visitors can search approved recipes by text, nation, taste and cooking time. Contributors receive a recipe form, while administrators receive a moderation screen.

The layout uses CSS Grid and a responsive breakpoint at 760 px. On narrow screens the recipe grid becomes a single column, the search form reflows, and the navigation reduces visual clutter. The subtle background animation respects `prefers-reduced-motion`.

## Code quality, testing and collaboration

The project uses small classes with single responsibilities, clear package boundaries, JavaDoc comments on core classes and custom exceptions for database and validation errors. JUnit tests cover role polymorphism, recipe moderation and timing, and thread-safe cache snapshots. GitHub Actions runs `mvn clean verify` on every push and pull request.

For collaboration, contributors should create a feature branch, keep changes within the relevant package, run `mvn clean verify`, open a pull request and request review before merging to `main`. See [CONTRIBUTING.md](../CONTRIBUTING.md) for the working agreement.

## Extra effort

The project adds moderated publishing, role-based permissions, a synchronized scheduled metrics cache, responsive filters and a motion-safe live background beyond the minimum CRUD flow.
