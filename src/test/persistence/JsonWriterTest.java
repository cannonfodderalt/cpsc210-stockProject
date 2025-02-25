package persistence;

import model.Portfolio;
import model.StockCatalog;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest {
    private Portfolio portfolio;

    @BeforeEach
    public void runBefore() {
        portfolio = new Portfolio(1000);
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
            writer.write(portfolio, s);
            writer.close();

            JsonReader reader = new JsonReader("./data/writer/testEmptyPortfolio.json",
                    "./data/writer/testEmptyStockCatalog.json");
            portfolio = reader.portfolioRead();
            s = reader.stockCatalogRead();
            assertEquals(1000, portfolio.getBalance());
            assertTrue(portfolio.getStockList().isEmpty());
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
            portfolio.getStockList().put("STBL", 5);
            portfolio.getStockList().put("AAPL", 10);
            JsonWriter writer = new JsonWriter("./data/writer/testGeneralPortfolio.json", 
                    "./data/writer/testGeneralStockCatalog.json");
            writer.open();
            writer.write(portfolio, s);
            writer.close();
            JsonReader reader = new JsonReader("./data/writer/testGeneralPortfolio.json",
                    "./data/writer/testGeneralStockCatalog.json");
            portfolio = reader.portfolioRead();
            s = reader.stockCatalogRead();
            assertEquals(1000, portfolio.getBalance());
            assertFalse(portfolio.getStockList().containsKey("abc"));
            assertEquals(portfolio.getStockList().get("AAPL"), 10);
            assertEquals(portfolio.getStockList().get("STBL"), 5);
            assertEquals(s.getStockList().size(), 1);
            assertEquals(s.getStockList().get(0).getName(), "AAPL");
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}