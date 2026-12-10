package com.recipely.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserFactoryTest {
    @Test
    void factoryCreatesRoleSpecificUsers() {
        User contributor = UserFactory.create("Maya", "maya@example.com", "hash", Role.CONTRIBUTOR);
        User administrator = UserFactory.create("Avery", "admin@example.com", "hash", Role.ADMIN);

        assertInstanceOf(Contributor.class, contributor);
        assertTrue(contributor.canSubmitRecipes());
        assertFalse(contributor.canModerateRecipes());
        assertInstanceOf(Administrator.class, administrator);
        assertTrue(administrator.canModerateRecipes());
    }
}
