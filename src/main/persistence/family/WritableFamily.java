package persistence.family;

import org.json.JSONObject;

// Based on implementation from "WorkRoomApp" example application provided
public interface WritableFamily {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
