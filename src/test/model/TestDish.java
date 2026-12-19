package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class TestDish {
    private Dish pie;
    private List<Ingredient> ingredientsNeeded;
    private Ingredients ingredients;
    private List<Ingredient> ingredientsList;
    private Ingredient apple;
    private Ingredient beef;
    private Ingredient banana;
    private Family family;
    private Member john;
    private Member anne;

    @BeforeEach
    void runBefore() {
        ingredientsNeeded = new ArrayList<>();
        pie = new Dish("Pie", ingredientsNeeded, 60);
        ingredients = new Ingredients();
        ingredientsList = ingredients.getIngredients();
        apple = new Ingredient("Apple", "Fruit", 4);
        beef = new Ingredient("Beef", "Meat", 5);
        banana = new Ingredient("Banana", "Fruit", 2);
        family = new Family();
        john = new Member("John");
        john.addPreference(pie);
        john.addAllergy(apple);
        john.addAllergy(banana);
        anne = new Member("Anne");
    }

    @Test
    void testConstructor() {
        assertEquals("Pie", pie.getName());
        assertEquals(0, pie.getIngredients().size());
        assertEquals(60, pie.getPrepTime());
    }

    @Test
    void testMissingIngredients() {
        ingredientsNeeded.add(apple);
        ingredientsNeeded.add(banana);
        ingredientsNeeded.add(beef);
        assertEquals(3, pie.missingIngredients(ingredients).size());
        assertEquals("4 Apple", pie.missingIngredients(ingredients).get(0));
        assertEquals("2 Banana", pie.missingIngredients(ingredients).get(1));
        assertEquals("5 Beef", pie.missingIngredients(ingredients).get(2));
        Ingredient apple1 = new Ingredient("Apple", "Fruit", 1);
        ingredientsList.add(apple1);
        ingredientsList.add(beef);
        assertEquals(2, pie.missingIngredients(ingredients).size());
        assertEquals("3 Apple", pie.missingIngredients(ingredients).get(0));
        assertEquals("2 Banana", pie.missingIngredients(ingredients).get(1));
    }

    @Test
    void testMakeMeal() {
        ingredientsNeeded.add(apple);
        ingredientsNeeded.add(banana);
        Ingredient banana4 = new Ingredient("Banana", "Fruit", 4);
        this.ingredientsList.add(beef);
        this.ingredientsList.add(apple);
        this.ingredientsList.add(banana4);
        pie.makeMeal(ingredients);
        assertEquals(beef, this.ingredientsList.get(0));
        assertEquals(5, this.ingredientsList.get(0).getQuantity());
        assertEquals(0, apple.getQuantity());
        assertEquals(banana4, this.ingredientsList.get(1));
        assertEquals(2, this.ingredientsList.get(1).getQuantity());
        ingredientsNeeded.clear();
        ingredientsNeeded.add(banana);
        ingredientsNeeded.add(beef);
        pie.makeMeal(ingredients);
        assertEquals(0, this.ingredientsList.size());
        assertEquals(0, banana4.getQuantity());
        assertEquals(0, beef.getQuantity());
        pie.makeMeal(ingredients);
        assertEquals(0, this.ingredientsList.size());
    }

    @Test
    void testNoOneAllergic() {
        ingredientsNeeded.add(beef);
        family.addFamilyMembers(john);
        family.addFamilyMembers(anne);
        assertTrue(pie.noOneAllergic(family));
        ingredientsNeeded.add(apple);
        assertFalse(pie.noOneAllergic(family));
        ingredientsNeeded.add(banana);
        assertFalse(pie.noOneAllergic(family));
    }

    @Test
    void testSetIsFavourite() {
        pie.setIsFavourite();
        assertTrue(pie.getIsFavourite());
    }
}
