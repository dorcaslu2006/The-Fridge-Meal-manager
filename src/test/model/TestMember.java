package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestMember {
    private Member testMember;
    private List<Dish> preferences;
    private List<Ingredient> allergies;
    private Dish pizza;
    private Dish soup;
    private Ingredient peanut;
    private Ingredient cashew;

    @BeforeEach
    void runBefore() {
        testMember = new Member("John");
        preferences = testMember.getPreferences();
        allergies = testMember.getAllergies();
        pizza = new Dish("Pizza", allergies, 60);
        soup = new Dish("Soup", allergies, 60);
        peanut = new Ingredient("Peanut", "Nut", 2);
        cashew = new Ingredient("Cashew", "Nut", 2);
    }

    @Test
    void testConstructor() {
        assertEquals("John", testMember.getName());
        assertEquals(0, preferences.size());
        assertEquals(0, allergies.size());
    }

    @Test
    void testAddPreference() {
        testMember.addPreference(pizza);
        assertEquals(1, preferences.size());
        assertEquals(pizza, preferences.get(0));
        testMember.addPreference(soup);
        assertEquals(2, preferences.size());
        assertEquals(pizza, preferences.get(0));
        assertEquals(soup, preferences.get(1));
        testMember.addPreference(pizza);
        assertEquals(2, preferences.size());
        assertEquals(pizza, preferences.get(0));
        assertEquals(soup, preferences.get(1));
    }

    @Test
    void testAddAllergie() {
        testMember.addAllergy(peanut);
        assertEquals(1, allergies.size());
        assertEquals(peanut, allergies.get(0));
        testMember.addAllergy(cashew);
        assertEquals(2, allergies.size());
        assertEquals(peanut, allergies.get(0));
        assertEquals(cashew, allergies.get(1));
        testMember.addAllergy(peanut);
        assertEquals(2, allergies.size());
        assertEquals(peanut, allergies.get(0));
        assertEquals(cashew, allergies.get(1));
    }
}
