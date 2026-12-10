package com.recipely.model;

import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RecipeTest {
    @Test
    void recipeCalculatesTotalTimeAndSupportsModeration() {
        Recipe recipe = new Recipe();
        recipe.setPrepMinutes(12);
        recipe.setCookMinutes(18);
        recipe.setIngredients(List.of("Chickpeas", "Lemon"));

        recipe.changeStatus(RecipeStatus.APPROVED);

        assertEquals(30, recipe.getTotalMinutes());
        assertEquals(RecipeStatus.APPROVED, recipe.getStatus());
        assertEquals(2, recipe.getIngredients().size());
    }
}
