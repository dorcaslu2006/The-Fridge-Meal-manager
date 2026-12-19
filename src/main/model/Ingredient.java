package model;

import java.util.Objects;

import org.json.JSONObject;

import persistence.ingredients.WritableIngredients;

// Represents an ingredient having a name, category, quantity, daysTillExpire and status.
// It allows quantity, daysTillExpire and status to be updated according to conditions.
public class Ingredient implements WritableIngredients {
    private String name;
    private String category;
    private int quantity;

    /*
     * REQUIRES: name length and quantity > 0, 
     * EFFECTS: ingredient name, category and quantity are set to given parameter.
     */
    public Ingredient(String name, String category, int quantity) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    /*
     * EFFECTS: return true if quantity >= required
     */
    public boolean isEnough(int required) {
        return this.quantity >= required;
    }

    /*
     * REQUIRES: quantity > 0, required <= quantity
     * MODIFIES: this
     * EFFECTS: quantity is decreased or increased by required
     */
    public void updateQuantity(int quantity) {
        this.quantity += quantity;
    }

    public boolean isSameProduct(Ingredient item) {
        String itemName = item.getName();
        String itemCategory = item.getCategory();
        return name.equals(itemName) && category.equals(itemCategory);
    }

    public String getName() {
        return this.name;
    }

    public String getCategory() {
        return this.category;
    }

    public int getQuantity() {
        return this.quantity;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("category", category);
        json.put("quantity", quantity);
        return json;
    }

    @Override
    // Based on generated implementation from example provided on edX
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Ingredient ingredient = (Ingredient) obj;
        return quantity == ingredient.quantity 
            && Objects.equals(name, ingredient.name) 
            && Objects.equals(category, ingredient.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, category, quantity);
    }
}
