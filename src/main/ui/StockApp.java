package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

// Stock application
// Used TellerApp processCommand, runTeller, init, displayMenu
public class StockApp {
    private StockCatalog stockList; // list of all stocks
    private Portfolio portfolio; // user account
    private Scanner input; // Used to get input

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the stock application
    public StockApp() throws FileNotFoundException {
        jsonWriter = new JsonWriter("./data/portfolio.json", "./data/stockCatalog.json");
        jsonReader = new JsonReader("./data/portfolio.json", "./data/stockCatalog.json");
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: process user input
    public void runApp() {
        boolean run = true;
        String command = "";
        init();
        introduce();
        while (run) {
            menu();
            command = input.next().toLowerCase();
            if (command.equals("q")) {
                run = false;
                System.out.println("Do you want to save? (y)");
                command = input.next().toLowerCase();
                if (command.equals("y")) {
                    saveApp();
                }
            } else {
                processCommand(command);
            }
            changePrice();
        }
        endApp();
    }

    // MODIFIES: this
    // EFFECTS: initializes stocks, stockset, input and portfolio
    private void init() {
        stockList = new StockCatalog();
        input = new Scanner(System.in);

        Stock s1 = new Stock("STBL", 10, 100, 0);
        Stock s2 = new Stock("BTWN", 10, 100, 0.15);
        Stock s3 = new Stock("VOLT", 10, 100, 0.30);
        stockList.getStockList().add(s1);
        stockList.getStockList().add(s2);
        stockList.getStockList().add(s3);

        portfolio = new Portfolio(1000);
    }

    // EFFECTS: introduces the user to the program, loads data if specified
    private void introduce() {
        System.out.println("Welcome to Stock Simulator!");
        System.out.println("Here, you can buy, sell, or even create your own stocks!");
        System.out.println("There are three stocks set up:");
        System.out.println("STBL: the stable stock. This stock never changes its value.");
        System.out.println("VOLT: the volatile stock. This stock rapidly changes its value.");
        System.out.println("BTWN: the semi-stable stock. This stock changes its value in between the two others.");
        System.out.println("Press enter to start playing.");
        System.out.println("Alternatively, type load to load previous save data!");
        String command = input.nextLine().toLowerCase();
        if (command.equals("load")) {
            loadApp();
        }
    }

    // MODIFIES: this
    // EFFECTS: loads portfolio and stock catalog from file
    public void loadApp() {
        try {
            portfolio = jsonReader.portfolioRead();
            stockList = jsonReader.stockCatalogRead();
            System.out.println("Loaded portfolio from save");
        } catch (IOException e) {
            System.out.println("Unable to read from file");
        }
    }

    // EFFECTS: saves the workroom to file
    private void saveApp() {
        try {
            jsonWriter.open();
            jsonWriter.write(portfolio, stockList);
            jsonWriter.close();
            System.out.println("Data saved!");
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file.");
        }
    }

    // MODIFIES: this
    // EFFECTS: processes user command
    public void processCommand(String command) {
        switch (command) {
            case "b":
                balance();
                break;
            case "s":
                selectStock();
                break;
            case "l":
                listStock();
                break;
            case "c":
                createStock();
                break;
            case "p":
                listPortfolio();
                break;
            default:
                System.out.println("Selection not valid");
        }
    }

    // EFFECTS: Displays menu for user after every command
    private void menu() {
        System.out.println("\nCommands:");
        System.out.println("b -> View balance");
        System.out.println("s -> Buy or sell stock");
        System.out.println("l -> View stock list");
        System.out.println("p -> See your portfolio");
        System.out.println("c -> Create stock");
        System.out.println("q -> Quit");
    }

    // EFFECTS: Displays a list of all stocks names, number of shares, and current price
    public void listStock() {
        int count = 0;
        for (Stock s : stockList.getStockList()) {
            System.out.println("Name: " + s.getName());
            System.out.println("Total Shares: " + s.getShares());
            System.out.println("Current Price: $" + String.format("%.2f", s.getPrice()) + "\n");
            count++;
        }
        if (count == 0) {
            System.out.println("No stocks available!");
        }
    }

    // EFFECTS: Displays a list of all owned stocks
    public double listPortfolio() {
        double total = 0;
        for (String s : portfolio.getStockList().keySet()) {
            System.out.println("Name: " + s);
            System.out.println("Shares: " + portfolio.getStockList().get(s));
            for (Stock stock : stockList.getStockList()) {
                if (stock.getName().equals(s)) {
                    System.out.println("Price: $" + String.format("%.2f", stock.getPrice()) + "\n");
                    total += stock.getPrice() * portfolio.getStockList().get(s);
                    break;
                }
            }
        }
        if (total == 0) {
            System.out.println("You don't have any stocks!");
        } else {
            System.out.println("Total Stock value: $" + String.format("%.2f", total) + "\n");
        }
        return total;
    }

    // MODIFIES: this
    // EFFECTS: lets the user buy a stock
    public void buyStock(Stock s) throws InputMismatchException {
        System.out.println("How many shares would you like to buy?");
        int shares = input.nextInt();
        portfolio.buyStock(s, shares);
    }

    // MODIFIES: this
    // EFFECTS: lets the user sell a stock
    public void sellStock(Stock s) throws InputMismatchException {
        System.out.println("How many shares would you like to sell?");
        int shares = input.nextInt();
        portfolio.sellStock(s, shares);
    }

    // EFFECTS: lets the user select a stock to buy or sell
    public void selectStock() {
        System.out.println("What stock would you like to trade? (Enter stock name)");
        String name = input.next().toUpperCase();
        for (Stock s : stockList.getStockList()) {
            if (s.getName().equals(name)) {
                System.out.println("This stock currently costs $" + String.format("%.2f", s.getPrice()));
                System.out.println("Would you like to buy or sell?");
                String command = input.next().toLowerCase();
                double sharesRemaining;
                if (!portfolio.getStockList().containsKey(s.getName())) {
                    sharesRemaining = s.getShares();
                } else {
                    sharesRemaining = s.getShares() - portfolio.getStockList().get(name);
                }
                buyOrSell(s, command, name, sharesRemaining);
                return;
            }
        }
        System.out.println("Sorry, we couldn't find that stock.");
    }

    // MODIFIES: this
    // EFFECTS: Buys or sells a stock based on parameters given
    private void buyOrSell(Stock s, String command, String name, double sharesRemaining) {
        boolean validInput = false;
        while (!validInput) {
            try {
                switch (command) {
                    case "buy":
                        System.out.println("You have enough to buy "
                                + String.format("%.0f", Math.min(sharesRemaining,
                                        Math.floor(portfolio.getBalance() / s.getPrice()))));
                        buyStock(s);
                        break;
                    case "sell":
                        System.out.println("You currently have " + portfolio.getStockList().get(name) + " stocks.");
                        sellStock(s);
                        break;
                    default:
                        System.out.println("Invalid command.");
                }
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid number of shares.");
                input.next();
            }
        }
    }

    // EFFECTS: Prints user's current balance
    public double balance() {
        System.out.println("Balance: $" + String.format("%.2f", portfolio.getBalance()));
        return portfolio.getBalance();
    }

    // MODIFIES: this
    // EFFECTS: Creates a new stock with user input specification
    public void createStock() {
        System.out.println("Name of Stock:");
        String name = input.next().toUpperCase();

        System.out.println("Price: (Positive)");
        double price = input.nextDouble();

        System.out.println("Number of Shares (Positive Integer):");
        int shares = input.nextInt();

        System.out.println("Volatility (Between 0 and 1.0):");
        double volatility = input.nextDouble();
        if (!stockList.addStock(name, price, shares, volatility)) {
            System.out.println("Invalid Stock!");
            System.out.println("Possible reasons:");
            System.out.println("Name taken or empty, nonpositive price or shares, volatility out of range");
        } else {
            System.out.println("Stock added!");
        }
    }

    // MODIFIES: this
    // EFFECTS: changes all stocks based on their volatility level
    public void changePrice() {
        for (Stock s : stockList.getStockList()) {
            s.randomPrice();
        }
    }

    // EFFECTS: outputs portfolio then exits code
    public void endApp() {
        double total = 0;
        System.out.println("Thanks for playing!");
        System.out.println("\nYour final balance:");
        total += balance();
        System.out.println("\nYour stock portfolio:");
        total += listPortfolio();
        System.out.println("Total net worth: $" + String.format("%.2f", total));
        System.out.println("Thanks for playing!");
        System.exit(0);
    }
}
