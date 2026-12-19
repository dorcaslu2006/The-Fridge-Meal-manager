package model;

import org.json.JSONObject;

import persistence.family.WritableFamily;

import java.util.ArrayList;
import java.util.List;

// Represents a family member having a name, list of preferences and allergies.
// It adds preferences and allergies.
public class Member implements WritableFamily {
    private String name;
    private List<Dish> preferences;
    private List<Ingredient> allergies;
    
    /*
     * REQUIRES: name length > 0
     * EFFECTS: family member name is assigned by given parameter. 
     *          List of preferences and allergies is empty.
     */
    public Member(String name) {
        this.name = name;
        this.preferences = new ArrayList<>();
        this.allergies = new ArrayList<>();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds given dish to end of preference list if it's not already in the list 
     */
    public void addPreference(Dish dish) {
        if (!this.preferences.contains(dish)) {
            this.preferences.add(dish);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds given ingredient to end of allergie list if it's not already in the list 
     */
    public void addAllergy(Ingredient ingredient) {
        if (!this.allergies.contains(ingredient)) {
            this.allergies.add(ingredient);
        }
    }

    public String getName() {
        return this.name;  // stub
    }

    public List<Dish> getPreferences() {
        return this.preferences;  // stub
    }

    public List<Ingredient> getAllergies() {
        return this.allergies;  // stub
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }
}
