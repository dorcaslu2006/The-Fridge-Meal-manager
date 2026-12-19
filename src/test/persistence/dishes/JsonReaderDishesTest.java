package persistence.dishes;

import model.Dish;
import model.DishCollection;
import model.Ingredient;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderDishesTest extends JsonDishesTest {

    @Test
    void testReaderEmptyDishCollection() {
        JsonReaderDishCollection reader = new JsonReaderDishCollection("./data/dishCollection/testReaderEmptyDishCollection.json");
        try {
            DishCollection dc = reader.read();
            assertEquals(0, dc.getDishCollection().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralDishCollection() {
        List<Ingredient> ingredientsPie = new ArrayList<>();
        ingredientsPie.add(new Ingredient("apple", "fruit", 2));
        ingredientsPie.add(new Ingredient("banana", "fruit", 1));
        List<Ingredient> ingredientsSoup = new ArrayList<>();
        ingredientsSoup.add(new Ingredient("chicken", "meat", 1));
        ingredientsSoup.add(new Ingredient("carrot", "vegetable", 3));
        String path = "./data/dishCollection/testReaderGeneralDishCollection.json";
        JsonReaderDishCollection reader = new JsonReaderDishCollection(path);
        try {
            DishCollection dc = reader.read();
            List<Dish> dishes = dc.getDishCollection();
            assertEquals(2, dishes.size());
            checkDish("pie", ingredientsPie, 60, dishes.get(0));
            checkDish("soup", ingredientsSoup, 30, dishes.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}