package ui;

import javax.swing.*;
import javax.swing.table.*;

import java.util.Iterator;

import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.*;
import persistence.JsonReader;
import persistence.JsonWriter;

// Represents the StockApp GUI
public class StockGui {
    private JFrame frame;
    private JTable stockTable;
    private Timer timer;
    private DefaultTableModel model;

    private StockCatalog stockList; // list of all stocks
    private Portfolio portfolio; // user account

    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the stock application and initializes the json reader and
    // writer
    public StockGui() throws FileNotFoundException {
        jsonWriter = new JsonWriter("./data/portfolio.json", "./data/stockCatalog.json");
        jsonReader = new JsonReader("./data/portfolio.json", "./data/stockCatalog.json");
        stockInit();
        frameSetup();
        JTable table = createStockTable();
        frame.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(createPanel(), BorderLayout.SOUTH);
        frame.setVisible(true);
        int result = JOptionPane.showConfirmDialog(null, "Would you like to load the last save?", "Confirmation",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (result == JOptionPane.YES_OPTION) {
            loadApp();
        }
        refreshStockTable();
        timer = new Timer(5000, e -> {
            changePrice();
            refreshStockTable();
        });
        timer.start();
    }

    // MODIFIES: this
    // EFFECTS: initializes stocks, stockset, and portfolio
    private void stockInit() {
        stockList = new StockCatalog();

        Stock s1 = new Stock("STBL", 10, 100, 0);
        Stock s2 = new Stock("BTWN", 10, 100, 0.15);
        Stock s3 = new Stock("VOLT", 10, 100, 0.30);
        stockList.getStockList().add(s1);
        stockList.getStockList().add(s2);
        stockList.getStockList().add(s3);

        portfolio = new Portfolio(1000);
    }

    // MODIFIES: this
    // EFFECTS: sets up jFrame
    private void frameSetup() {
        frame = new JFrame("Stock Simulator");
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setUndecorated(true);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setLayout(new BorderLayout());

    }

    // MODIFIES: this
    // EFFECTS: creates the main panel with button listeners
    private JPanel createPanel() {
        JPanel panel = new JPanel();
        JButton buyButton = new JButton("Buy Stock");
        JButton sellButton = new JButton("Sell Stock");
        JButton portfolioButton = new JButton("View Portfolio");
        JButton createButton = new JButton("Create Stock");
        JButton quitButton = new JButton("Quit");
        panel.add(buyButton);
        panel.add(sellButton);
        panel.add(portfolioButton);
        panel.add(createButton);
        panel.add(quitButton);

        buyButton.addActionListener(e -> buyStock());
        sellButton.addActionListener(e -> sellStock());
        portfolioButton.addActionListener(e -> viewPortfolio());
        createButton.addActionListener(e -> createStock());
        quitButton.addActionListener(e -> {
            saveApp();
            printLog();
            frame.dispose();
        });

        return panel;
    }

    // EFFECTS: shows gui for buying a stock
    private void buyStock() {
        timer.stop();
        String stockName = JOptionPane.showInputDialog("Enter stock name:").toUpperCase();
        double sharesRemaining;
        Stock stock = findStock(stockName);
        if (stock == null) {
            JOptionPane.showMessageDialog(null, "Stock not found.");
            return;
        }
        sharesRemaining = findRemainingShares(stock);
        JOptionPane.showMessageDialog(null, "You have enough to buy "
                + String.format("%.0f", Math.min(sharesRemaining,
                        Math.floor(portfolio.getBalance() / stock.getPrice()))));
        String sharesStr = JOptionPane.showInputDialog("Enter shares to buy: ");
        int shares = Integer.parseInt(sharesStr);
        portfolio.buyStock(stock, shares);
        JOptionPane.showMessageDialog(null, "Stock purchased!");
        refreshStockTable();
        timer.start();
    }

    // EFFECTS: shows gui for selling a stock
    private void sellStock() {
        timer.stop();
        String stockName = JOptionPane.showInputDialog("Enter stock name:").toUpperCase();
        JOptionPane.showMessageDialog(null, "You currently have "
                + portfolio.getStockList().get(stockName) + " stocks.");
        Stock stock = findStock(stockName);
        if (stock == null) {
            JOptionPane.showMessageDialog(null, "Stock not found.");
            return;
        }
        String sharesStr = JOptionPane.showInputDialog("Enter shares to sell:");
        int shares = Integer.parseInt(sharesStr);
        portfolio.sellStock(stock, shares);
        JOptionPane.showMessageDialog(null, "Stock sold!");
        refreshStockTable();
        timer.start();
    }

    // EFFECTS: Finds stock with name "name"
    private Stock findStock(String name) {
        for (Stock s : stockList.getStockList()) {
            if (s.getName().equals(name)) {
                return s;
            }
        }
        return null;
    }

    // EFFECTS: finds remaining shares of stock that can be bought
    private double findRemainingShares(Stock stock) {
        if (!portfolio.getStockList().containsKey(stock.getName())) {
            return stock.getShares();
        } else {
            return stock.getShares() - portfolio.getStockList().get(stock.getName());
        }
    }

    // EFFECTS: shows gui for portfolio
    private void viewPortfolio() {
        double netWorth = portfolio.getBalance();
        StringBuilder portfolioText = new StringBuilder("Your Portfolio:\n");
        portfolioText.append("$" + String.format("%.2f", portfolio.getBalance()) + "\n");
        for (String stockName : portfolio.getStockList().keySet()) {
            portfolioText.append(stockName + " - Shares: " + portfolio.getStockList().get(stockName));
            portfolioText.append(", $" + String.format("%.2f", findStock(stockName).getPrice()) + " each\n");
            netWorth += findStock(stockName).getPrice() * portfolio.getStockList().get(stockName);
        }
        portfolioText.append("Net Worth: $" + String.format("%.2f", netWorth));
        JOptionPane.showMessageDialog(null, portfolioText.toString());
    }

    // MODIFIES: this
    // EFFECTS: creates stock table
    private JTable createStockTable() {
        String[] columns = { "Symbol", "Shares Remaining", "Current Price" };
        model = new DefaultTableModel(columns, 0);
        stockTable = new JTable(model);
        stockTable.setRowHeight(30);
        stockTable.setFont(new Font("Monospaced", Font.BOLD, 20));
        refreshStockTable();
        return stockTable;
    }

    // MODIFIES: this
    // EFFECTS: Updates stock table with new shares
    private void refreshStockTable() {
        model.setRowCount(0);
        for (Stock s : stockList.getStockList()) {
            model.addRow(new Object[] { s.getName(), (int) findRemainingShares(s),
                    "$" + String.format("%.2f", s.getPrice()) });
        }
    }

    // MODIFIES: this
    // EFFECTS: changes all stocks based on their volatility level
    public void changePrice() {
        for (Stock s : stockList.getStockList()) {
            s.randomPrice();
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
        int result = JOptionPane.showConfirmDialog(null, "Do you want to save?", "Confirmation",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (result == JOptionPane.NO_OPTION) {
            return;
        }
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
    // EFFECTS: Creates a new stock with user input specification
    public void createStock() {
        String name = JOptionPane.showInputDialog("Name of Stock:").toUpperCase();

        String p = JOptionPane.showInputDialog("Price: (Positive number)");
        double price = Double.parseDouble(p);

        String s = JOptionPane.showInputDialog("Number of Shares (Positive Integer):");
        int shares = Integer.parseInt(s);

        String v = JOptionPane.showInputDialog("Volatility (Between 0 and 1.0):");
        double volatility = Double.parseDouble(v);

        if (!stockList.addStock(name, price, shares, volatility)) {
            StringBuilder invalidText = new StringBuilder("Invalid Stock!\n");
            invalidText.append("Possible reasons:\n");
            invalidText.append("Name taken or empty, nonpositive price or shares, volatility out of range\n");
        } else {
            JOptionPane.showMessageDialog(null, "Stock added!");
            refreshStockTable();
        }
    }

    // EFFECTS: Prints event log to console
    private void printLog() {
        Iterator<model.Event> iter = EventLog.getInstance().iterator();
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }
    }
}
