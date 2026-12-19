package model;

import org.json.JSONObject;

import persistence.dishes.WritableDishCollection;

import java.util.ArrayList;
import java.util.List;

// Represents a dish having a name, an ingredient list and a preparation time (in minutes).
// It finds all the missing ingredients to prepare this dish and allows ingredients in the fridge
// to update quantity if some are used to make a meal. It also shows if any family members are
// allergic to the dish. It can also mark a dish as favourite.
public class Dish implements WritableDishCollection {
    private String name;
    private List<Ingredient> ingredients;
    private int prepTime;
    private boolean isFavourite;

    /*
     * REQUIRES: name length, ingredient list size and preparation time > 0, 
     * EFFECTS: dish name, ingredient list and preparation time is set to given values.
     */
    public Dish(String name, List<Ingredient> ingredients, int prepTime) {
        this.name = name;
        this.ingredients = ingredients;
        this.prepTime = prepTime;
        this.isFavourite = false;
    }

    @SuppressWarnings("methodlength")
    /*
     * EFFECTS: return list of string that includes the name and quantity
     *          of the ingredients required but is not in the fridge or the 
     *          quantity available is not enough.
     */
    public List<String> missingIngredients(Ingredients ingredients) {
        List<String> groceryList = new ArrayList<>();
        List<Ingredient> ingredientsList = ingredients.getIngredients();
        for (Ingredient need : this.ingredients) {
            int quantity = need.getQuantity();
            String name = need.getName();
            if (ingredientsList.size() == 0) {
                groceryList.add(quantity + " " + name);
                quantity = 0;
            }
            for (int i = 0; i < ingredientsList.size(); i++) {
                Ingredient have = ingredientsList.get(i);
                if (have.isSameProduct(need)) {
                    if (!have.isEnough(quantity)) {
                        quantity -= have.getQuantity();
                    } else {
                        quantity = 0;
                        break;
                    }
                }
            }
            if (quantity != 0) {
                groceryList.add(quantity + " " + name);
            }
        }
        return groceryList;
    }

    /*
     * REQUIRES: missingIngredients().size() == 0
     * MODIFIES: ingredient.quantity, ingredients
     * EFFECTS: updates required ingredients' quantity after using
     *          them in a meal and removes used up ingredients
     */
    public void makeMeal(Ingredients ingredients) {
        List<Ingredient> ingredientsList = ingredients.getIngredients();
        for (Ingredient need : this.ingredients) {
            int quantity = need.getQuantity();
            for (Ingredient have : ingredientsList) {
                if (have.isSameProduct(need)) {
                    have.updateQuantity(-quantity);
                    break;
                }
            }
        }
        ingredients.removeUsedUpIngredients();
    }

    /*
     * EFFECTS: return true if no member in the given family is
     *          allergic to any ingredients used in the dish
     */
    public boolean noOneAllergic(Family family) {
        for (Member member : family.getFamilyMembers()) {
            for (Ingredient ingredient : this.ingredients) {
                if (member.getAllergies().contains(ingredient)) {
                    return false;
                }
            }
        }
        return true;
    }


    public String getName() {
        return this.name;  // stub
    }

    public List<Ingredient> getIngredients() {
        return this.ingredients;  // stub
    }

    public int getPrepTime() {
        return this.prepTime;  // stub
    }

    public void setIsFavourite() {
        this.isFavourite = true;
    }

    public boolean getIsFavourite() {
        return this.isFavourite;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("ingredients", ingredients);
        json.put("prepTime", prepTime);
        return json;
    }
}
