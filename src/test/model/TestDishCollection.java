package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class TestDishCollection {
    private DishCollection testDishCollection;
    private List<Dish> dishes;
    private List<Ingredient> i1;
    private List<Ingredient> i2;
    private List<Ingredient> i3;
    private Dish pizza;
    private Dish pie;
    private Dish soup;
    private Ingredient apple;
    private Ingredient beef;
    private Ingredient banana;

    @BeforeEach
    void runBefore() {
        testDishCollection = new DishCollection();
        dishes = testDishCollection.getDishCollection();
        i1 = new ArrayList<>();
        i2 = new ArrayList<>();
        i3 = new ArrayList<>();
        pie = new Dish("Pie", i1, 30);
        pizza = new Dish("Pizza", i2, 60);
        soup = new Dish("Soup", i3, 10);
        apple = new Ingredient("Apple", "Fruit", 1);
        beef = new Ingredient("Beef", "Meat", 2);
        banana = new Ingredient("Banana", "Fruit", 3);
    }

    @Test
    void testConstructor() {
        assertEquals(0, dishes.size());
    }

    @Test
    void testAddDishToCollection() {
        testDishCollection.addDishToCollection(pie);
        assertEquals(1, dishes.size());
        assertEquals(pie, dishes.get(0));
        testDishCollection.addDishToCollection(pizza);
        assertEquals(2, dishes.size());
        assertEquals(pie, dishes.get(0));
        assertEquals(pizza, dishes.get(1));
        testDishCollection.addDishToCollection(pie);
        assertEquals(2, dishes.size());
        assertEquals(pie, dishes.get(0));
        assertEquals(pizza, dishes.get(1));
    }

    @Test
    void testRemoveDishFromCollection() {
        testDishCollection.addDishToCollection(pie);
        assertEquals(1, dishes.size());
        assertEquals(pie, dishes.get(0));
        testDishCollection.addDishToCollection(pizza);
        assertEquals(2, dishes.size());
        assertEquals(pie, dishes.get(0));
        assertEquals(pizza, dishes.get(1));
        testDishCollection.removeDishFromCollection(soup);
        assertEquals(2, dishes.size());
        assertEquals(pie, dishes.get(0));
        assertEquals(pizza, dishes.get(1));
        testDishCollection.removeDishFromCollection(pizza);
        assertEquals(1, dishes.size());
        assertEquals(pie, dishes.get(0));

    }

    @Test
    void testFilterCollectionByPrepTime() {
        assertEquals(0, testDishCollection.filterCollectionByPrepTime(30).size());
        testDishCollection.addDishToCollection(pie);
        testDishCollection.addDishToCollection(pizza);
        testDishCollection.addDishToCollection(soup);
        assertEquals(3, testDishCollection.filterCollectionByPrepTime(60).size());
        assertEquals(pie, testDishCollection.filterCollectionByPrepTime(60).get(0));
        assertEquals(pizza, testDishCollection.filterCollectionByPrepTime(60).get(1));
        assertEquals(soup, testDishCollection.filterCollectionByPrepTime(60).get(2));
        assertEquals(1, testDishCollection.filterCollectionByPrepTime(15).size());
        assertEquals(soup, testDishCollection.filterCollectionByPrepTime(15).get(0));
        assertEquals(0, testDishCollection.filterCollectionByPrepTime(5).size());

    }

    @Test
    void testFilterCollectionByAvailableIngredients() {
        Ingredients ingredients = new Ingredients();
        assertEquals(0, testDishCollection.filterCollectionByAvailableIngredients(ingredients).size());
        i1.add(apple);
        i1.add(beef);
        i2.add(beef);
        i2.add(banana);
        i3.add(apple);
        ingredients.updateIngredients(i3);
        testDishCollection.addDishToCollection(pie);
        testDishCollection.addDishToCollection(pizza);
        assertEquals(0, testDishCollection.filterCollectionByAvailableIngredients(ingredients).size());
        testDishCollection.addDishToCollection(soup);
        assertEquals(1, testDishCollection.filterCollectionByAvailableIngredients(ingredients).size());
        assertEquals(soup, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(0));
        ingredients.updateIngredients(i2);
        assertEquals(3, testDishCollection.filterCollectionByAvailableIngredients(ingredients).size());
        assertEquals(pie, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(0));
        assertEquals(pizza, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(1));
        assertEquals(soup, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(2));
        Ingredient banana4 = new Ingredient("Banana", "Fruit", 4);
        i1.add(banana4);
        assertEquals(2, testDishCollection.filterCollectionByAvailableIngredients(ingredients).size());
        assertEquals(pizza, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(0));
        assertEquals(soup, testDishCollection.filterCollectionByAvailableIngredients(ingredients).get(1));
    }

    @Test
    void testFilterCollectionByPreference() {
        Family family = new Family();
        Member john = new Member("John");
        Member anne = new Member("Anne");
        family.addFamilyMembers(john);
        family.addFamilyMembers(anne);
        assertEquals(0, testDishCollection.filterCollectionByPreference(family).size());
        john.addPreference(pie);
        assertEquals(0, testDishCollection.filterCollectionByPreference(family).size());
        testDishCollection.addDishToCollection(pie);
        testDishCollection.addDishToCollection(pizza);
        testDishCollection.addDishToCollection(soup);
        assertEquals(1, testDishCollection.filterCollectionByPreference(family).size());
        assertEquals(pie, testDishCollection.filterCollectionByPreference(family).get(0));
        anne.addPreference(pie);
        assertEquals(1, testDishCollection.filterCollectionByPreference(family).size());
        assertEquals(pie, testDishCollection.filterCollectionByPreference(family).get(0));
        anne.addPreference(soup);
        assertEquals(2, testDishCollection.filterCollectionByPreference(family).size());
        assertEquals(pie, testDishCollection.filterCollectionByPreference(family).get(0));
        assertEquals(soup, testDishCollection.filterCollectionByPreference(family).get(1));
    }
}
