package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.ingredients.WritableIngredients;

import java.util.ArrayList;
import java.util.List;

// Represents a list of ingredients in the fridge. It removes used up ingredients in the list
// and updates the list after grocery shopping by adding and combining ingredients
public class Ingredients implements WritableIngredients {
    private List<Ingredient> ingredients;

    /*
     * EFFECTS: ingredients is an empty list of ingredient
     */
    public Ingredients() {
        ingredients = new ArrayList<>();
    }

    /*
     * MODIFIES: this
     * EFFECTS: ingredients with 0 quantity are removed from the list;
     *          do nothing if the list is empty
     */
    public void removeUsedUpIngredients() {
        List<Ingredient> toRemove = new ArrayList<>();
        for (Ingredient ingredient : ingredients) {
            if (ingredient.getQuantity() == 0) {
                toRemove.add(ingredient);
            }
        }
        ingredients.removeAll(toRemove);
    }

    /*
     * REQUIRES: grocery != empty
     * MODIFIES: this
     * EFFECTS: grocery is added to the end of ingredients in initial order;
     *          do not add to the end of list if it contains the same product;
     *          instead update the quantity of the ingredient
     */
    public void updateIngredients(List<Ingredient> grocery) {
        if (ingredients.size() != 0) {
            for (Ingredient item : grocery) {
                int itemQuantity = item.getQuantity();
                boolean success = false;
                for (Ingredient ingredient : this.ingredients) {
                    if (ingredient.isSameProduct(item)) {
                        ingredient.updateQuantity(itemQuantity);
                        success = true;
                    }
                }
                if (!success) {
                    this.ingredients.add(item);
                    EventLog eventLog = EventLog.getInstance();
                    Event event = new Event("New ingredients added to fridge!");
                    eventLog.logEvent(event);
                }
            }
        } else {
            this.ingredients.addAll(grocery);
            EventLog eventLog = EventLog.getInstance();
            Event event = new Event("New ingredients added to fridge!");
            eventLog.logEvent(event);
        }
    }

    /*
     * EFFECTS: returns filtered list of ingredients of this.ingredients according to given category
     */
    public List<Ingredient> filter(String category) {
        List<Ingredient> ingredients = new ArrayList<>();
        for (Ingredient i : this.ingredients) {
            if (i.getCategory().equalsIgnoreCase(category)) {
                ingredients.add(i);
            }
        }
        EventLog eventLog = EventLog.getInstance();
        Event event = new Event("Ingredients filtered by category!");
        eventLog.logEvent(event);
        return ingredients;
    } 

    public List<Ingredient> getIngredients() {
        return this.ingredients;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("ingredients", ingredientsToJson());
        return json;
    }

    // EFFECTS: returns things in this workroom as a JSON array
    private JSONArray ingredientsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Ingredient i : ingredients) {
            jsonArray.put(i.toJson());
        }

        return jsonArray;
    }

}
