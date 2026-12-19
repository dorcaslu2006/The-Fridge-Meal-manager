package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.family.WritableFamily;

import java.util.ArrayList;
import java.util.List;

// Represent a family having a list of members. It adds members to the family
// and gets the current list of family members.
public class Family implements WritableFamily {
    private List<Member> family;

    /*
     * EFFECTS: constructs an empty list of members in the family
     */
    public Family() {
        this.family = new ArrayList<>();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a family member to the end of member list if they're not already in the list
     */
    public void addFamilyMembers(Member member) {
        if (!this.family.contains(member)) {
            this.family.add(member);
        }
    }

    public List<Member> getFamilyMembers() {
        return this.family;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("members", membersToJson());
        return json;
    }

    // EFFECTS: returns members in this family as a JSON array
    private JSONArray membersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Member m : family) {
            jsonArray.put(m.toJson());
        }

        return jsonArray;
    }
}
