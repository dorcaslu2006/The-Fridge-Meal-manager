package persistence.dishes;

import model.Dish;
import model.DishCollection;
import model.Ingredient;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterDishesTest extends JsonDishesTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriterDishCollection writer = new JsonWriterDishCollection("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyDishCollection() {
        try {
            DishCollection dc = new DishCollection();
            String path1 = "./data/dishCollection/testWriterEmptyDishCollection.json";
            JsonWriterDishCollection writer = new JsonWriterDishCollection(path1);
            writer.open();
            writer.write(dc);
            writer.close();

            String path2 = "./data/dishCollection/testWriterEmptyDishCollection.json";
            JsonReaderDishCollection reader = new JsonReaderDishCollection(path2);
            dc = reader.read();
            assertEquals(0, dc.getDishCollection().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralDishCollection() {
        try {
            List<Ingredient> ingredientsPie = new ArrayList<>();
            ingredientsPie.add(new Ingredient("apple", "fruit", 2));
            ingredientsPie.add(new Ingredient("banana", "fruit", 1));
            List<Ingredient> ingredientsSoup = new ArrayList<>();
            ingredientsSoup.add(new Ingredient("chicken", "meat", 1));
            ingredientsSoup.add(new Ingredient("carrot", "vegetable", 3));
            DishCollection dc = new DishCollection();
            dc.addDishToCollection(new Dish("soup", ingredientsSoup, 30));
            dc.addDishToCollection(new Dish("pie", ingredientsPie, 60));
            String path1 = "./data/dishCollection/testWriterGeneralDishCollection.json";
            JsonWriterDishCollection writer = new JsonWriterDishCollection(path1);
            writer.open();
            writer.write(dc);
            writer.close();

            String path2 = "./data/dishCollection/testWriterGeneralDishCollection.json";
            JsonReaderDishCollection reader = new JsonReaderDishCollection(path2);
            dc = reader.read();
            List<Dish> dishes = dc.getDishCollection();
            assertEquals(2, dishes.size());
            checkDish("soup", ingredientsSoup, 30, dishes.get(0));
            checkDish("pie", ingredientsPie, 60, dishes.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}