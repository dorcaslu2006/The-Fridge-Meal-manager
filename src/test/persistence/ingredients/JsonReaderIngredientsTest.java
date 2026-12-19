package persistence.ingredients;

import model.Ingredient;
import model.Ingredients;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderIngredientsTest extends JsonIngredientsTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReaderIngredients reader = new JsonReaderIngredients("./data/noSuchFile.json");
        try {
            Ingredients in = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyIngredients() {
        JsonReaderIngredients reader = new JsonReaderIngredients("./data/ingredients/testReaderEmptyIngredients.json");
        try {
            Ingredients in = reader.read();
            assertEquals(0, in.getIngredients().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralIngredients() {
        JsonReaderIngredients reader = new JsonReaderIngredients("./data/ingredients/testReaderGeneralIngredients.json");
        try {
            Ingredients in = reader.read();
            List<Ingredient> ingredients = in.getIngredients();
            assertEquals(2, ingredients.size());
            checkIngredient("apple", "fruit", 2, ingredients.get(0));
            checkIngredient("chicken", "meat", 1, ingredients.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}