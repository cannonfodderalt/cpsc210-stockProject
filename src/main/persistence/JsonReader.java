package persistence;

import model.Portfolio;
import model.Stock;
import model.StockCatalog;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads portfolio and stock catalog from JSON data stored in file
// Used JsonSerializationDemo read, readFile
public class JsonReader {
    private String portfolioSource;
    private String stockCatalogSource;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String portfolioSource, String stockCatalogSource) {
        this.portfolioSource = portfolioSource;
        this.stockCatalogSource = stockCatalogSource;
    }

    // EFFECTS: reads portfolio from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Portfolio portfolioRead() throws IOException {
        String jsonData = readFile(portfolioSource);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsePortfolio(jsonObject);
    }

    // EFFECTS: reads stockCatalog from file and returns it;
    // throws IOException if an error occurs reading data from file
    public StockCatalog stockCatalogRead() throws IOException {
        String jsonData = readFile(stockCatalogSource);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseStockCatalog(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses portfolio from JSON object and returns it
    private Portfolio parsePortfolio(JSONObject jsonObject) {
        double balance = jsonObject.getDouble("balance");
        Portfolio p = new Portfolio(balance);
        addStocks(p, jsonObject);
        return p;
    }

    // EFFECTS: parses stock catalog from JSON object and returns it
    private StockCatalog parseStockCatalog(JSONObject jsonObject) {
        StockCatalog sc = new StockCatalog();
        addCatalog(sc, jsonObject);
        return sc;
    }

    // MODIFIES: p
    // EFFECTS: parses thingies from JSON object and adds them to stockList in Portfolio
    private void addStocks(Portfolio p, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("stocks");
        for (Object json : jsonArray) {
            JSONObject nextStock = (JSONObject) json;
            String symbol = nextStock.getString("symbol");
            int quantity = nextStock.getInt("quantity");
            p.getStockList().put(symbol, quantity);
        }
    }

    // MODIFIES: sc
    // EFFECTS: parses thingies from JSON object and adds them to stockCatalog
    private void addCatalog(StockCatalog sc, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("catalog");
        for (Object json : jsonArray) {
            JSONObject nextStock = (JSONObject) json;
            String name = nextStock.getString("name");
            double price = nextStock.getDouble("price");
            int shares = nextStock.getInt("shares");
            double volatility = nextStock.getDouble("volatility");
            sc.getStockList().add(new Stock(name, price, shares, volatility));
        }
    }
}
