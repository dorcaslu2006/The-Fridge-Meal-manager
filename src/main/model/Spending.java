package model;

import org.json.JSONObject;

import persistence.spendings.WritableSpendings;

// Represent the current mounth's spending on grocery having an amount (in dollars) and a budget (in dollars).
// It adds 
public class Spending implements WritableSpendings {
    private static final int DEFULT_BUDGET = 300;
    private int amount;
    private int budget;

    /*
     * REQUIRES: DEFULT_BUDGET >= 0
     * EFFECTS: constructs current month's spending with an initial amount of 0 and a budget set to DEFULT_BUDGET
     */
    public Spending() {
        this.amount = 0;
        this.budget = DEFULT_BUDGET;
    }

    /*
     * REQUIRES: amount > 0
     * MODIFIES: this
     * EFFECTS: adds amount (in dollar) to total current spent
     */
    public void addAmount(int amount) {
        this.amount += amount;
    }

    /*
     * EFFECTS: returns remaining budget after current spent
     */
    public int remainingBudget() {
        return this.budget - this.amount;
    }

     /*
     * EFFECTS: return true if remaining budget is negative
     */
    public boolean isOverBudget() {
        return this.amount > this.budget;
    }

    public int getAmount() {
        return this.amount;
    }

    public void setBudget(int amount) {
        this.budget = amount;
    }

    public int getBudget() {
        return this.budget;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("amount", this.amount);
        json.put("budget", this.budget);
        return json;
    }
}
