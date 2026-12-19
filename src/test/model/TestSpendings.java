package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestSpendings {
    private Spendings testSpendings;
    private List<Spending> spendings;
    private Spending s1;
    private Spending s2;

    @BeforeEach
    void runBefore() {
        testSpendings = new Spendings();
        spendings = testSpendings.getSpendings();
        s1 = new Spending();
        s1.addAmount(105);
        s2 = new Spending();
        s2.addAmount(200);
    }

    @Test
    void testConstructor() {
        assertEquals(0, spendings.size());
    }

    @Test
    void testAddNewSpending() {
        testSpendings.addNewSpending(s1);
        assertEquals(1, spendings.size());
        assertEquals(105, spendings.get(0).getAmount());
        assertEquals(300, spendings.get(0).getBudget());
        testSpendings.addNewSpending(s2);
        assertEquals(2, spendings.size());
        assertEquals(105, spendings.get(0).getAmount());
        assertEquals(300, spendings.get(0).getBudget());
        assertEquals(200, spendings.get(1).getAmount());
        assertEquals(300, spendings.get(1).getBudget());
    }

    @Test
    void testAverageSpending() {
        assertEquals(0, testSpendings.averageSpending());
        spendings.add(s1);
        spendings.add(s2);
        assertEquals(152, testSpendings.averageSpending());
    }
}
