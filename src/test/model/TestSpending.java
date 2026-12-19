package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSpending {
    private Spending testSpending;

    @BeforeEach
    void runBefore() {
        testSpending = new Spending();
    }

    @Test
    void testConstructor() {
        assertEquals(0, testSpending.getAmount());
        assertEquals(300, testSpending.getBudget());
    }

    @Test
    void testAddAmount() {
        testSpending.addAmount(100);
        assertEquals(100, testSpending.getAmount());
        testSpending.addAmount(50);
        assertEquals(150, testSpending.getAmount());
    }

    @Test
    void testRemainingBudget() {
        testSpending.addAmount(100);
        assertEquals(200, testSpending.remainingBudget());
        testSpending.addAmount(200);
        assertEquals(0, testSpending.remainingBudget());
        testSpending.addAmount(100);
        assertEquals(-100, testSpending.remainingBudget());
    }

    @Test
    void testIsOverBudget() {
        testSpending.addAmount(100);
        assertFalse(testSpending.isOverBudget());
        testSpending.addAmount(200);
        assertFalse(testSpending.isOverBudget());
        testSpending.addAmount(50);
        assertTrue(testSpending.isOverBudget());
        testSpending.setBudget(500);
        assertEquals(testSpending.getBudget(), 500);
        assertFalse(testSpending.isOverBudget());
    }

}
