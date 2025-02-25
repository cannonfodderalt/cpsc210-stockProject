package model;

import org.json.JSONObject;

// Represents a stock with a name, value, number of shares, volatility level (percentage of total)
public class Stock {
    private String name; // Full stock name
    private double price; // price of stock
    private int shares; // number of shares
    private double volatility; // volatility level (0.00 to 1.00)

    private double random; // stores random percentage for testing

    // REQUIRES: name.length() > 0, price > 0, shares > 0, 0 <= volatility <= 1.00
    // EFFECTS: creats a stock with name, price, volatility and shares
    public Stock(String name, double price, int shares, double volatility) {
        this.name = name;
        this.price = price;
        this.shares = shares;
        this.volatility = volatility;
        this.random = 0;
    }

    public String getName() {
        return this.name;
    }

    public double getPrice() {
        return this.price;
    }

    public int getShares() {
        return this.shares;
    }

    public double getVolatility() {
        return this.volatility;
    }

    public double getRandom() {
        return this.random;
    }

    // REQUIRES: price > 0
    // MODIFIES: this
    // EFFECTS: Sets this.price to price
    public void setPrice(double price) {
        this.price = price;
    }

    // MODIFIES: this
    // EFFECTS: Randomly changes the stock value based on its volatility
    //          Can go up or down randomly within the range, 
    //          where the volatility is its max percentage increase or decrease
    public void randomPrice() {
        // 2 * volatility to account for positive or negative then subtract to center at zero
        this.random = (Math.random() * 2 * this.volatility) - this.volatility;
        // since its a percentage, times by share price
        this.price += (this.price * this.random);
    }

    // EFFECTS: returns stock as json
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("price", price);
        json.put("shares", shares);
        json.put("volatility", volatility);
        return json;
    }
}