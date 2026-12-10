# Contributing to Recipely

## Working agreement

1. Create a feature branch from `main` with a concise name such as `feature/recipe-search`.
2. Keep changes within the relevant module: `model`, `repository`, `service`, `web`, `webapp` or `test`.
3. Run `mvn clean verify` locally before opening a pull request.
4. Describe the user-facing change, the files changed and the verification steps in the pull request.
5. Request review before merging. Keep `main` deployable and let GitHub Actions pass before the merge.

## Code conventions

- Keep servlet, service and repository responsibilities separate.
- Use prepared statements for all SQL parameters.
- Add a focused JUnit test when behaviour changes.
- Use meaningful names and preserve the existing Java formatting style.
