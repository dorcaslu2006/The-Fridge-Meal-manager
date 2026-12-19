package persistence.dishes;

import model.Ingredient;
import model.Dish;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

public class JsonDishesTest {
    protected void checkDish(String name, List<Ingredient> ingredients, int prepTime, Dish dish) {
        assertEquals(name, dish.getName());
        assertEquals(ingredients, dish.getIngredients());
        assertEquals(prepTime, dish.getPrepTime());
    }
}
