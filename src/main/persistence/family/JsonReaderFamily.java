package persistence.family;

import model.Family;
import model.Member;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads family from JSON data stored in file
// Based on implementation from "WorkRoomApp" example application provided
public class JsonReaderFamily {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReaderFamily(String source) {
        this.source = source;
    }

    // EFFECTS: reads family from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Family read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseFamily(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses family from JSON object and returns it
    private Family parseFamily(JSONObject jsonObject) {
        Family fm = new Family();
        addMembers(fm, jsonObject);
        return fm;
    }

    // MODIFIES: fm
    // EFFECTS: parses members from JSON object and adds them to family
    private void addMembers(Family fm, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("members");
        for (Object json : jsonArray) {
            JSONObject nextMember = (JSONObject) json;
            addMember(fm, nextMember);
        }
    }

    // MODIFIES: fm
    // EFFECTS: parses member from JSON object and adds it to family
    private void addMember(Family fm, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Member member = new Member(name);
        fm.addFamilyMembers(member);
    }
}
