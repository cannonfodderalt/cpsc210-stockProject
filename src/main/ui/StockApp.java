package ui;

import java.util.HashSet;
import java.util.Scanner;

import model.Portfolio;
import model.Stock;

// Stock application
public class StockApp {
    private HashSet<Stock> stockSet; // list of all stocks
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
    // EFFECTS: initializes stocks and account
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
    // EFFECTS: Adds a new stock with user input specification
    //          In input, name.length() > 0, price > 0, shares > 0, 0 < volatility < 0.30
    public void addStock() {
        //stub
    }
}
