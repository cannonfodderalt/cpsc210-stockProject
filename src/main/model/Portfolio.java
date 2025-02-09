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

    // REQUIRES amount > 0
    // MODIFIES: this
    // EFFECTS: Add amount to num stocks owned in stockList
    //          If stock not in stockList, add stock with amount shares
    public void buyStock(Stock s, int amount) {
        if (!this.stockList.containsKey(s.getName())) {
            if (s.getShares() < amount) {
                System.out.println("Sorry! There are not enough shares for you to buy!");
                return;
            }
            this.stockList.put(s.getName(), amount);
        } else {
            if (s.getShares() < this.stockList.get(s.getName()) + amount) {
                System.out.println("Sorry! There are not enough shares remaining for you to buy!");
                return;
            }
            this.stockList.put(s.getName(), this.stockList.get(s.getName()) + amount)   ;
        }
    }

    // REQUIRES amount > 0
    // MODIFIES: this
    // EFFECTS: Subtract amount to num stocks owned in stockList
    //          If stock has 0 shares, remove from hashmap
    public void sellStock(Stock s, int amount) {
        if (this.stockList.get(s.getName()) == amount) {
            this.stockList.remove(s.getName());
        } else {
            if (this.stockList.get(s.getName()) < amount) {
                System.out.println("You don't have that many shares!");
                return;
            }
            this.stockList.put(s.getName(), this.stockList.get(s.getName()) - amount);
        }
    }
}
