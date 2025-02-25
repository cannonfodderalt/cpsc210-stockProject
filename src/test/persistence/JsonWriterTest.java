package persistence;

import model.Portfolio;
import model.StockCatalog;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {
    @Test
    void testWriterInvalidFile() {
        try {
            Portfolio p = new Portfolio(1000);
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json",
            "./data/testGeneralStockCatalog.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPortfolio() {
        try {
            Portfolio p = new Portfolio(1000);
            StockCatalog s = new StockCatalog();
            JsonWriter writer = new JsonWriter("./data/writer/testEmptyPortfolio.json",
            "./data/writer/testEmptyStockCatalog.json");
            writer.open();
            writer.write(p, s);
            writer.close();

            JsonReader reader = new JsonReader("./data/writer/testEmptyPortfolio.json",
            "./data/writer/testEmptyStockCatalog.json");
            p = reader.portfolioRead();
            s = reader.stockCatalogRead();
            assertEquals(1000, p.getBalance());
            assertTrue(p.getStockList().isEmpty());
            assertTrue(s.getStockList().isEmpty());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPortfolio() {
        try {
            Portfolio p = new Portfolio(500);
            StockCatalog s = new StockCatalog();
            s.addStock("AAPL", 150.0, 10, 0.2);
            p.getStockList().put("STBL", 5);
            p.getStockList().put("AAPL", 10);
            JsonWriter writer = new JsonWriter("./data/writer/testGeneralPortfolio.json", 
            "./data/writer/testGeneralStockCatalog.json");
            writer.open();
            writer.write(p, s);
            writer.close();

            JsonReader reader = new JsonReader("./data/writer/testGeneralPortfolio.json",
            "./data/writer/testGeneralStockCatalog.json");
            p = reader.portfolioRead();
            s = reader.stockCatalogRead();
            assertEquals(500, p.getBalance());
            assertFalse(p.getStockList().containsKey("abc"));
            assertTrue(p.getStockList().containsKey("AAPL"));
            assertTrue(p.getStockList().containsKey("STBL"));
            assertEquals(p.getStockList().get("AAPL"), 10);
            assertEquals(p.getStockList().get("STBL"), 5);
            assertEquals(s.getStockList().size(), 1);
            assertEquals(s.getStockList().get(0).getName(), "AAPL");

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}