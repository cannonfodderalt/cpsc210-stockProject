package ui;

import java.util.ArrayList;
import java.util.Scanner;

import model.Portfolio;
import model.Stock;

// Stock application
public class StockApp {
    private ArrayList<Stock> stockSet; // list of all stocks
    private Portfolio portfolio;     // user account
    private Scanner input;           // Used to get input

    // EFFECTS: runs the stock application
    public StockApp() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: process user input
    public void runApp() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: initializes stocks, stockset, input and portfolio
    private void init() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    public void processCommand() {
        //stub
    }

    // EFFECTS: Displays menu for user after every command
    private void menu() {
        //stub
    }

    // EFFECTS: Displays a list of all stocks names, number of shares, and current price
    public void listStock() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: lets the user buy a stock
    public void buyStock() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: lets the user sell a stock
    public void sellStock() {
        //stub
    }

    // EFFECTS: lets the user select a stock
    public void selectStock() {
        //stub
    }

    // EFFECTS: Prints user's current balance
    public void balance() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: Creates a new stock with user input specification
    public void createStock() {
        //stub
    }

    // REQUIRES: name.length() > 0, price > 0, shares > 0, 0 < volatility < 0.30, name must be unique
    // MODIFIES: this
    // EFFECTS: Adds the new stock to stockSet
    public void addStock(String name, double price, int shares, double volatility) {
        //stub
    }
}
