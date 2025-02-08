package model;

import java.util.HashMap;

// Represents a portfolio with a balance ($), stock list (Symbol, Num. Owned),
// and passive income ($)
public class Portfolio {
    private double balance; // Account balance
    private HashMap<String, Integer> stockList; // Hashmap of stocks owned (Symbol, Num owned)
    private double passive; // Amount of passive income earned per month

    // REQUIRES: balance > 0
    // EFFECTS: sets this.balance to balance
    //          sets stocklist to empty hash map
    //          sets balance to 0
    public Portfolio(double balance) {
        //stub
    }

    // always outputs to two decimal places
    public double getBalance() {
        return 0.00; //stub
    }

    // always outputs to two decimal places
    public double getPassive() {
        return 0.00; //stub
    }

    public HashMap<String, Integer> getStockList() {
        return null; //stub
    }

    // REQUIRES: balance > 0
    // MODIFIES: this
    // EFFECTS: Increases this.balance by balance
    public boolean increaseBalance(double balance) {
        return false; //stub
    }

    // REQUIRES: this.balance - balance > 0, balance > 0
    // MODIFIES: this
    // EFFECTS: Decrases this.balance by balance
    public boolean decreaseBalance(double balance) {
        return false; //stub
    }

    // REQUIRES amount > 0
    // MODIFIES: this
    // EFFECTS: Add amount to num stocks owned in stockList
    //          If stock not in stockList, add stock with amount shares
    public void buyStock(Stock s, int amount) {
        //stub
    }

    // REQUIRES amount > 0, num of stock - amount >= 0
    // MODIFIES: this
    // EFFECTS: Subtract amount to num stocks owned in stockList
    //          If stock has 0 shares, remove from hashmap
    public void sellStock(Stock s, int amount) {
        //stub
    }
}
