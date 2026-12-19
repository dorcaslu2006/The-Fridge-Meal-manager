package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class TestIngredients {
    private Ingredients testIngredients;
    private List<Ingredient> ingredientList;
    private Ingredient apple;
    private Ingredient beef;
    private Ingredient banana;

    @BeforeEach
    void runBefore() {
        testIngredients = new Ingredients();
        ingredientList = testIngredients.getIngredients();
        apple = new Ingredient("Apple", "Fruit", 3);
        beef = new Ingredient("Beef", "Meat", 1);
        banana = new Ingredient("Banana", "Fruit", 4);

    }

    @Test
    void testConstructor() {
        assertEquals(0, ingredientList.size());
    }

    @Test
    void testRemoveUsedUpIngredients() {
        ingredientList.add(apple);
        ingredientList.add(beef);
        testIngredients.removeUsedUpIngredients();
        assertEquals(2, ingredientList.size());
        assertEquals(apple, ingredientList.get(0));
        assertEquals(beef, ingredientList.get(1));
        apple.updateQuantity(-3);
        testIngredients.removeUsedUpIngredients();
        assertEquals(1, ingredientList.size());
        assertEquals(beef, ingredientList.get(0));
    }

    @Test
    void testUpdateIngredientsWithoutCombining() {
        List<Ingredient> grocery = new ArrayList<>();
        grocery.add(apple);
        grocery.add(beef);
        testIngredients.updateIngredients(grocery);
        assertEquals(2, ingredientList.size());
        assertEquals(apple, ingredientList.get(0));
        assertEquals(beef, ingredientList.get(1));
        grocery.clear();
        grocery.add(banana);
        testIngredients.updateIngredients(grocery);
        assertEquals(3, ingredientList.size());
        assertEquals(apple, ingredientList.get(0));
        assertEquals(beef, ingredientList.get(1));
        assertEquals(banana, ingredientList.get(2));
    }

    @Test
    void testUpdateIngredientsWithDifferntName() {
        List<Ingredient> grocery = new ArrayList<>();
        grocery.add(beef);
        grocery.add(banana);
        ingredientList.add(apple);
        testIngredients.updateIngredients(grocery);
        assertEquals(3, ingredientList.size());
        assertEquals(apple, ingredientList.get(0));
        assertEquals(beef, ingredientList.get(1));
        assertEquals(banana, ingredientList.get(2));
    }

    @Test
    void testUpdtaeIngredientsWithDifferntCategory() {
        List<Ingredient> grocery = new ArrayList<>();
        Ingredient apple2 = new Ingredient("Apple", "Meat", 1);
        grocery.add(apple);
        grocery.add(beef);
        grocery.add(banana);
        ingredientList.add(apple2);
        testIngredients.updateIngredients(grocery);
        assertEquals(4, ingredientList.size());
        assertEquals(apple2, ingredientList.get(0));
        assertEquals(apple, ingredientList.get(1));
        assertEquals(beef, ingredientList.get(2));
        assertEquals(banana, ingredientList.get(3));
    }

    @Test
    void testUpdateIngredientsWithSameNameAndCategrory() {
        List<Ingredient> grocery = new ArrayList<>();
        grocery.add(apple);
        grocery.add(beef);
        grocery.add(banana);
        ingredientList.add(apple);
        testIngredients.updateIngredients(grocery);
        assertEquals(3, ingredientList.size());
        assertEquals(apple, ingredientList.get(0));
        assertEquals(beef, ingredientList.get(1));
        assertEquals(banana, ingredientList.get(2));
        assertEquals(6, apple.getQuantity());
    } 

    @Test
    void testFilter() {
        assertTrue(testIngredients.filter("fruit").isEmpty());
        ingredientList.add(apple);
        ingredientList.add(banana);
        ingredientList.add(beef);
        assertTrue(testIngredients.filter("vegetable").isEmpty());

        assertEquals(2, testIngredients.filter("fruit").size());
        assertEquals(apple, testIngredients.filter("fruit").get(0));
        assertEquals(banana, testIngredients.filter("fruit").get(1));

        assertEquals(2, testIngredients.filter("Fruit").size());
        assertEquals(apple, testIngredients.filter("fruit").get(0));
        assertEquals(banana, testIngredients.filter("fruit").get(1));

        assertEquals(1, testIngredients.filter("meat").size());
        assertEquals(beef, testIngredients.filter("meat").get(0));
    }
}
