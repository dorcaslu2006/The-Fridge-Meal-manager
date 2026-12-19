package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.spendings.WritableSpendings;

import java.util.ArrayList;
import java.util.List;

// Represents a list of spending. It adds given spending to the list
// and calculates the average spending amount base on spendings in list.
public class Spendings implements WritableSpendings {
    private List<Spending> spendings;

    /*
     * EFFECTS: constructs an empty list of monthly spendings on grocery
     */
    public Spendings() {
        this.spendings = new ArrayList<>();
    }

    /*
     * EFFECTS: adds a new monthly spending to the end of spending list
     */
    public void addNewSpending(Spending spending) {
        this.spendings.add(spending);
    }

    /*
     * EFFECTS: return rounded average amount spent from spendings; return 0 if spendings is empty
     */
    public int averageSpending() {
        int total = 0;
        int count = this.spendings.size();
        if (count == 0) {
            return 0;
        }
        for (Spending spending : this.spendings) {
            total += spending.getAmount();
        }
        int average = Math.round(total / count);
        return average;
    }

    public List<Spending> getSpendings() {
        return this.spendings;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("spendings", spendingsToJson());
        return json;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray spendingsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Spending s : spendings) {
            jsonArray.put(s.toJson());
        }

        return jsonArray;
    }
}