package persistence.ingredients;

import model.Ingredient;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonIngredientsTest {
    protected void checkIngredient(String name, String category, int quantity, Ingredient ingredient) {
        assertEquals(name, ingredient.getName());
        assertEquals(category, ingredient.getCategory());
        assertEquals(quantity, ingredient.getQuantity());
    }
}
