package persistence.dishes;

import org.json.JSONObject;

// Based on implementation from "WorkRoomApp" example application provided
public interface WritableDishCollection {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
