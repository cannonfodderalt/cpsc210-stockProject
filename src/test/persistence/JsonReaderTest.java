package persistence;

import model.Portfolio;
import model.StockCatalog;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json", 
                "./data/reader/noSuchFile.json");
        try {
            reader.portfolioRead();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
        try {
            reader.stockCatalogRead();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testReaderEmptyPortfolio() {
        JsonReader reader = new JsonReader("./data/reader/testEmptyPortfolio.json",
                "./data/reader/testEmptyStockCatalog.json");
        try {
            Portfolio p = reader.portfolioRead();
            StockCatalog s = reader.stockCatalogRead();
            assertEquals(0, p.getBalance());
            assertTrue(p.getStockList().isEmpty());
            assertTrue(s.getStockList().isEmpty());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralPortfolio() {
        JsonReader reader = new JsonReader("./data/reader/testReaderGeneralPortfolio.json",
                "./data/reader/testReaderGeneralStockCatalog.json");
        try {
            Portfolio p = reader.portfolioRead();
            StockCatalog s = reader.stockCatalogRead();
            assertEquals(1000, p.getBalance());
            assertTrue(p.getStockList().containsKey("STBL"));
            assertTrue(p.getStockList().containsKey("VOLT"));
            assertEquals(p.getStockList().get("STBL"), 10);
            assertEquals(p.getStockList().get("VOLT"), 5);
            assertEquals(2, s.getStockList().size());
            assertTrue(s.getStockList().get(0).getName().equals("STBL"));
            assertEquals(s.getStockList().get(0).getPrice(), 10);
            assertEquals(s.getStockList().get(0).getShares(), 100);
            assertEquals(s.getStockList().get(0).getVolatility(), 0);
            assertTrue(s.getStockList().get(1).getName().equals("VOLT"));
            assertEquals(s.getStockList().get(1).getPrice(), 11);
            assertEquals(s.getStockList().get(1).getShares(), 150);
            assertEquals(s.getStockList().get(1).getVolatility(), 0.3);
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}