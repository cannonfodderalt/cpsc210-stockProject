package model;

// Represents a stock with a name, value, number of shares, volatility level (percentage of total)
public class Stock {
    private String name; // Full stock name
    private double price; // price of stock
    private int shares; // number of shares
    private double volatility; // volatility level (0.00 to 0.30)

    // REQUIRES: name.length() > 0, price > 0, shares > 0, 0 < volatility < 0.30
    // EFFECTS: creats a stock with name, price, volatility and shares
    public Stock(String name, double price, int shares, double volatility) {
        //stub
    }

    public String getName() {
        return ""; //stub
    }

    // always to 2 decimal places
    public double getPrice() {
        return 0.0; //stub
    }

    public int getShares() {
        return 0;
    }

    public double getVolatility() {
        return 0.0;
    }

    // REQUIRES: price > 0
    // MODIFIES: this
    // EFFECTS: Sets this.price to price
    public void setPrice(double price) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: Randomly changes the stock value based on its volatility
    //          Can go up or down randomly within the range, 
    //          where the volatility is its max percentage increase or decrease
    public void randomPrice() {
        //stub
    }
}
