package persistence.spendings;

import model.Spendings;
import model.Spending;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads spending collection from JSON data stored in file
// Based on implementation from "WorkRoomApp" example application provided
public class JsonReaderSpendings {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReaderSpendings(String source) {
        this.source = source;
    }

    // EFFECTS: reads spending collection from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Spendings read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseSpendings(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses spending collection from JSON object and returns it
    private Spendings parseSpendings(JSONObject jsonObject) {
        Spendings sp = new Spendings();
        addSpendings(sp, jsonObject);
        return sp;
    }

    // MODIFIES: sp
    // EFFECTS: parses spendings from JSON object and adds them to spending collection
    private void addSpendings(Spendings sp, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("spendings");
        for (Object json : jsonArray) {
            JSONObject nextSpending = (JSONObject) json;
            addSpending(sp, nextSpending);
        }
    }

    // MODIFIES: sp
    // EFFECTS: parses spending from JSON object and adds it to spending collection
    private void addSpending(Spendings sp, JSONObject jsonObject) {
        int amount = jsonObject.getInt("amount");
        int budget = jsonObject.getInt("budget");
        Spending spending = new Spending();
        spending.addAmount(amount);
        spending.setBudget(budget);
        sp.addNewSpending(spending);
    }
}
