package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestIngredient {
    private Ingredient testIngredient;
    
    @BeforeEach
    void runBefore() {
        testIngredient = new Ingredient("Apple", "Fruit", 3);
    }

    @Test
    void testConstructor() {
        assertEquals("Apple", testIngredient.getName());
        assertEquals("Fruit", testIngredient.getCategory());
        assertEquals(3, testIngredient.getQuantity());
    }

    @Test
    void testReduceQuantity() {
        testIngredient.updateQuantity(-1);
        assertEquals(2, testIngredient.getQuantity());
        testIngredient.updateQuantity(-2);
        assertEquals(0, testIngredient.getQuantity());
    }

    @Test
    void testIsEnough() {
        assertTrue(testIngredient.isEnough(3));
        assertTrue(testIngredient.isEnough(2));
        assertFalse(testIngredient.isEnough(11));
    }

    @Test
    void testHashCode() {
        Ingredient ingredient1 = new Ingredient("Apple", "Fruit", 3);
        Ingredient ingredient2 = new Ingredient("Apple", "Fruit", 2);
        Ingredient ingredient3 = new Ingredient("Apple", "meat", 3);
        Ingredient ingredient4 = new Ingredient("banana", "Fruit", 3);
        assertEquals(ingredient1.hashCode(), testIngredient.hashCode());
        assertFalse(ingredient2.equals(testIngredient));
        assertFalse(ingredient3.equals(testIngredient));
        assertFalse(ingredient4.equals(testIngredient));
    }
}
