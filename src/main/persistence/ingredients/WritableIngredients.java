package persistence.ingredients;

import org.json.JSONObject;

// Based on implementation from "WorkRoomApp" example application provided
public interface WritableIngredients {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
