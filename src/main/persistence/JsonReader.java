package persistence;

import model.Portfolio;
import model.StockCatalog;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads portfolio and stock catalog from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        //stub
    }

    // EFFECTS: reads portfolio from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Portfolio read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) {
        return "";
    }

    // EFFECTS: parses portfolio from JSON object and returns it
    private Portfolio parsePortfolio(JSONObject jsonObject) {
        return null; //stub
    }

    // MODIFIES: p
    // EFFECTS: parses thingies from JSON object and adds them to stockList in Portfolio
    private void addStocks(Portfolio p, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: sc
    // EFFECTS: parses thingies from JSON object and adds them to stockCatalog
    private void addCatalog(StockCatalog sc, JSONObject jsonObject) {
        //stub
    }
}
