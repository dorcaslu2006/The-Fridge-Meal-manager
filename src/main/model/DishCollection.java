package model;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.dishes.WritableDishCollection;

import java.util.ArrayList;
import java.util.List;

// Represents a list of dish collection. It adds and removes dish from collection.
// It also filters the list by preparation time, available ingredients and family preferences.
public class DishCollection implements WritableDishCollection {
    private List<Dish> dishCollection;

    /*
     * EFFECTS: constructs an empty list of dishes
     */
    public DishCollection() {
        dishCollection = new ArrayList<>();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds given dish to list if it's not already in the list 
     */
    public void addDishToCollection(Dish dish) {
        if (!this.dishCollection.contains(dish)) {
            this.dishCollection.add(dish);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: removes given dish from list if it's not already not in the list 
     */
    public void removeDishFromCollection(Dish dish) {
        if (this.dishCollection.contains(dish)) {
            this.dishCollection.remove(dish);
        }
    }

    /*
     * REQUIRES: minutes >= 0
     * EFFECTS: filters dishes that take at most given time (in minutes) to prepare
     */
    public List<Dish> filterCollectionByPrepTime(int minutes) {
        List<Dish> dishes = new ArrayList<>();
        for (Dish dish : dishCollection) {
            if (dish.getPrepTime() <= minutes) {
                dishes.add(dish);
            }
        }
        return dishes;
    }

    /*
     * REQUIRES: ingredients.getIngredients().size() > 0
     * EFFECTS: filters dishes that can be made by what's in the fridge (ingredients)
     */
    public List<Dish> filterCollectionByAvailableIngredients(Ingredients ingredients) {
        List<Dish> dishes = new ArrayList<>();
        for (Dish dish : this.dishCollection) {
            boolean success = true;
            for (Ingredient ingredient : dish.getIngredients()) {
                if (!ingredients.getIngredients().contains(ingredient)) {
                    success = false;
                }
            }
            if (success) {
                dishes.add(dish);
            }
        }
        return dishes;
    }

    /*
     * REQUIRES: family.getFamilyMembers().size() > 0
     * EFFECTS: filters dishes that appears in family members' preference list of dishes
     */
    public List<Dish> filterCollectionByPreference(Family family) {
        List<Dish> dishes = new ArrayList<>();
        for (Dish dish : this.dishCollection) {
            boolean success = false;
            for (Member member : family.getFamilyMembers()) {
                if (member.getPreferences().contains(dish)) {
                    success = true;
                }
            }
            if (success) {
                dishes.add(dish);
            }
        }
        return dishes;
    }

    public List<Dish> getDishCollection() {
        return this.dishCollection;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("dishes", dishesToJson());
        return json;
    }

    // EFFECTS: returns dishes in this dish collection as a JSON array
    private JSONArray dishesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Dish d : dishCollection) {
            jsonArray.put(d.toJson());
        }

        return jsonArray;
    }

}
