package persistence;

import model.Portfolio;
import model.StockCatalog;

import org.json.JSONObject;


import java.io.*;

// Represents a writer that writes JSON representation of portfolio to file
// Uses JsonSerializationDemo methods open, close
public class JsonWriter {
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of portfolio and StockCatalog to file
    public void write(Portfolio p, StockCatalog s) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        //stub
    }
}
