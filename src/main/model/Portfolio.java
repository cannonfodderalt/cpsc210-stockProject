package model;

import java.util.HashMap;

// Represents a portfolio with a balance ($), stock list (Symbol, Num. Owned), and passive income ($)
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

    public double getBalance() {
        return 0.0; //stub
    }

    public double getPassive() {
        return 0.0; //stub
    }

    public HashMap<String, Integer> getStockList() {
        return null; //stub
    }

    // REQUIRES: this.balance - balance > 0
    // MODIFIES: this
    // EFFECTS: Changes this.balance by balance
    //          Increase if sign is true
    //          Decrease if sign is false
    public void changeBalance(double balance, boolean sign) {
        //stub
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
    public void sellStock(Stock s, int amount) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: Adds stock to stockList
    public void addStock(Stock s) {
        //stub
    }
}
