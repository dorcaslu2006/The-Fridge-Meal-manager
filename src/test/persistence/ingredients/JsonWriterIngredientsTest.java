package persistence.ingredients;

import model.Ingredient;
import model.Ingredients;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterIngredientsTest extends JsonIngredientsTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriterIngredients writer = new JsonWriterIngredients("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyIngredients() {
        try {
            Ingredients in = new Ingredients();
            JsonWriterIngredients writer = new JsonWriterIngredients("./data/ingredients/testWriterEmptyIngredients.json");
            writer.open();
            writer.write(in);
            writer.close();

            JsonReaderIngredients reader = new JsonReaderIngredients("./data/ingredients/testWriterEmptyIngredients.json");
            in = reader.read();
            assertEquals(0, in.getIngredients().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralIngredients() {
        try {
            Ingredients in = new Ingredients();
            List<Ingredient> grocery = new ArrayList<>();
            grocery.add(new Ingredient("chicken", "meat", 1));
            grocery.add(new Ingredient("apple", "fruit", 2));
            in.updateIngredients(grocery);
            JsonWriterIngredients writer = new JsonWriterIngredients("./data/ingredients/testWriterGeneralIngredients.json");
            writer.open();
            writer.write(in);
            writer.close();

            JsonReaderIngredients reader = new JsonReaderIngredients("./data/ingredients/testWriterGeneralIngredients.json");
            in = reader.read();
            List<Ingredient> ingredients = in.getIngredients();
            assertEquals(2, ingredients.size());
            checkIngredient("chicken", "meat", 1, ingredients.get(0));
            checkIngredient("apple", "fruit", 2, ingredients.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}