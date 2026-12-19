package persistence.ingredients;

import model.Ingredients;
import model.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads ingredients from JSON data stored in file
// Based on implementation from "WorkRoomApp" example application provided
public class JsonReaderIngredients {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReaderIngredients(String source) {
        this.source = source;
    }

    // EFFECTS: reads ingredients from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Ingredients read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseIngredients(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses ingredients from JSON object and returns it
    private Ingredients parseIngredients(JSONObject jsonObject) {
        Ingredients in = new Ingredients();
        addIngredients(in, jsonObject);
        return in;
    }

    // MODIFIES: in
    // EFFECTS: parses ingredients from JSON object and adds them to ingredient collection
    private void addIngredients(Ingredients in, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("ingredients");
        for (Object json : jsonArray) {
            JSONObject nextIngredient = (JSONObject) json;
            addIngredient(in, nextIngredient);
        }
    }

    // MODIFIES: in
    // EFFECTS: parses ingredient from JSON object and adds it to ingredient collection
    private void addIngredient(Ingredients in, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String category = jsonObject.getString("category");
        int quantity = jsonObject.getInt("quantity");
        Ingredient ingredient = new Ingredient(name, category, quantity);
        List<Ingredient> grocery = new ArrayList<>();
        grocery.add(ingredient);
        in.updateIngredients(grocery);
    }
}
