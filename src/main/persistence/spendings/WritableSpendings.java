package persistence.spendings;

import org.json.JSONObject;

// Based on implementation from "WorkRoomApp" example application provided
public interface WritableSpendings {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
