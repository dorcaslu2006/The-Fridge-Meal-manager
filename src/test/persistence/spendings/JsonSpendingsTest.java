package persistence.spendings;

import model.Spending;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonSpendingsTest {
    protected void checkSpending(int amount, int budget, Spending spending) {
        assertEquals(amount, spending.getAmount());
        assertEquals(budget, spending.getBudget());
    }
}
