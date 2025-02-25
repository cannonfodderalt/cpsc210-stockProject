package persistence;

import model.Portfolio;
import model.StockCatalog;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {
    private Portfolio p;

    @BeforeEach
    public void runBefore() {
        p = new Portfolio(1000);
    }

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json",
                    "./data/testGeneralStockCatalog.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testWriterEmptyPortfolio() {
        try {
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
    public void testWriterGeneralPortfolio() {
        try {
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
            assertEquals(1000, p.getBalance());
            assertFalse(p.getStockList().containsKey("abc"));
            assertEquals(p.getStockList().get("AAPL"), 10);
            assertEquals(p.getStockList().get("STBL"), 5);
            assertEquals(s.getStockList().size(), 1);
            assertEquals(s.getStockList().get(0).getName(), "AAPL");
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}