package persistence;

import model.Portfolio;
import model.StockCatalog;

import org.json.JSONObject;


import java.io.*;

// Represents a writer that writes JSON representation of portfolio to file
// Uses JsonSerializationDemo methods open, close, saveToFile
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter portfolioWriter;
    private PrintWriter stockCatalogWriter;
    private String portfolioDestination;
    private String stockCatalogDestination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String portfolioDestination, String stockCatalogDestination) {
        this.portfolioDestination = portfolioDestination;
        this.stockCatalogDestination = stockCatalogDestination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        portfolioWriter = new PrintWriter(new File(portfolioDestination));
        stockCatalogWriter = new PrintWriter(new File(stockCatalogDestination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of portfolio and StockCatalog to file
    public void write(Portfolio p, StockCatalog s) {
        JSONObject portfolioJson = p.toJson();
        JSONObject stockCatalogJson = s.toJson();
        saveToFile(portfolioJson.toString(TAB), stockCatalogJson.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        portfolioWriter.close();
        stockCatalogWriter.close();
    }

    
    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String portfolioJson, String stockCatalogJson) {
        portfolioWriter.print(portfolioJson);
        stockCatalogWriter.print(stockCatalogJson);
    }
}
