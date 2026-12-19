package persistence.dishes;

import model.DishCollection;
import model.Dish;
import model.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads dish collection from JSON data stored in file
// Based on implementation from "WorkRoomApp" example application provided
public class JsonReaderDishCollection {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReaderDishCollection(String source) {
        this.source = source;
    }

    // EFFECTS: reads dish collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public DishCollection read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseDishCollection(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses dish collection from JSON object and returns it
    private DishCollection parseDishCollection(JSONObject jsonObject) {
        DishCollection dc = new DishCollection();
        addDishes(dc, jsonObject);
        return dc;
    }

    // MODIFIES: dc
    // EFFECTS: parses dishes from JSON object and adds them to dish collection
    private void addDishes(DishCollection dc, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("dishes");
        for (Object json : jsonArray) {
            JSONObject nextDish = (JSONObject) json;
            addDish(dc, nextDish);
        }
    }

    // MODIFIES: dc
    // EFFECTS: parses dish from JSON object and adds it to dish collection
    private void addDish(DishCollection dc, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        JSONArray ingredientsArray = jsonObject.getJSONArray("ingredients");
        List<Ingredient> ingredients = new ArrayList<>();
        for (int i = 0; i < ingredientsArray.length(); i++) {
            JSONObject ingredientJson = ingredientsArray.getJSONObject(i);
            String ingName = ingredientJson.getString("name");
            String category = ingredientJson.optString("category", "Unknown");
            int quantity = ingredientJson.optInt("quantity", 0);
            Ingredient ingredient = new Ingredient(ingName, category, quantity);
            ingredients.add(ingredient);
        }
        int prepTime = jsonObject.getInt("prepTime");
        Dish dish = new Dish(name, ingredients, prepTime);
        dc.addDishToCollection(dish);
    }
}
