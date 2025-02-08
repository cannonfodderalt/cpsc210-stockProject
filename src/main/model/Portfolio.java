package model;

import java.util.HashMap;

// Represents a portfolio with a balance ($) and stock list (Symbol, Num. Owned)
public class Portfolio {
    private double balance; // Account balance
    private HashMap<String, Integer> stockList; // Hashmap of stocks owned (Symbol, Num owned)

    // REQUIRES: balance > 0
    // EFFECTS: sets this.balance to balance
    //          sets stocklist to empty hash map
    //          sets balance to 0
    public Portfolio(double balance) {
        this.balance = balance;
        this.stockList = new HashMap<String, Integer>();
    }

    // always outputs to two decimal places
    public double getBalance() {
        return this.balance;
    }

    public HashMap<String, Integer> getStockList() {
        return this.stockList;
    }

    // REQUIRES: balance > 0
    // MODIFIES: this
    // EFFECTS: Increases this.balance by balance
    public void increaseBalance(double balance) {
        this.balance += balance;
    }

    // REQUIRES: this.balance - balance > 0, balance > 0
    // MODIFIES: this
    // EFFECTS: Decrases this.balance by balance
    public void decreaseBalance(double balance) {
        this.balance -= balance;
    }

    // REQUIRES amount > 0, s.getShares() > amount + shares owned
    // MODIFIES: this
    // EFFECTS: Add amount to num stocks owned in stockList
    //          If stock not in stockList, add stock with amount shares
    public void buyStock(Stock s, int amount) {
        if (!this.stockList.containsKey(s.getName())) {
            this.stockList.put(s.getName(), amount);
        } else {
            this.stockList.put(s.getName(), this.stockList.get(s.getName()) + amount);
        }
    }

    // REQUIRES amount > 0, num of stock - amount >= 0
    // MODIFIES: this
    // EFFECTS: Subtract amount to num stocks owned in stockList
    //          If stock has 0 shares, remove from hashmap
    public void sellStock(Stock s, int amount) {
        if (this.stockList.get(s.getName()) == amount) {
            this.stockList.remove(s.getName());
        } else {
            this.stockList.put(s.getName(), this.stockList.get(s.getName()) - amount);
        }
    }
}
