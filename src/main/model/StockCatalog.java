package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

// Represents full stock catalog
public class StockCatalog {
    private ArrayList<Stock> stockList;

    // EFFECTS: Creates stock catalog
    public StockCatalog() {
        stockList = new ArrayList<Stock>();
    }

    public ArrayList<Stock> getStockList() {
        return stockList;
    }

    // MODIFIES: this
    // EFFECTS: Adds the new stock to stockSet, returns true
    //          Returns false if new stock does not meet criteria
    public boolean addStock(String name, double price, int shares, double volatility) {
        if (name.length() == 0 || price <= 0 || shares <= 0 || volatility < 0 || volatility > 1.0) {
            return false;
        }
        for (Stock s : stockList) {
            if (s.getName().equals(name)) {
                return false;
            }
        }
        stockList.add(new Stock(name, price, shares, volatility));
        EventLog.getInstance().logEvent(new Event("Stock added: Name - " + name
                 + ", $" + price + ", Shares -  " + shares + ", Volatility - " + volatility + "."));
        return true;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("catalog", stocksToJson());
        return json;
    }

    // EFFECTS: returns catalog as json
    private JSONArray stocksToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Stock s : stockList) {
            jsonArray.put(s.toJson());
        }

        return jsonArray;
    }
}
