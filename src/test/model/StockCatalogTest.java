package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class StockCatalogTest {
    private StockCatalog stockApp;

    @BeforeEach
    public void runBefore() {
        stockApp = new StockCatalog();
        stockApp.getStockList().add(new Stock("STBL", 10, 100, 0));
    }

    @Test
    public void testAddStock() {
        assertFalse(stockApp.addStock("", 1, 1, 0));
        assertFalse(stockApp.addStock("STBL", 1, 1, 0));
        assertFalse(stockApp.addStock("e", 0, 1, 0));
        assertFalse(stockApp.addStock("e", 1, 0, 0));
        assertFalse(stockApp.addStock("e", -1, 1, 0));
        assertFalse(stockApp.addStock("e", 1, -1, 0));
        assertFalse(stockApp.addStock("e", 1, 1, 1.01));
        assertFalse(stockApp.addStock("e", 1, 1, -1));
        assertTrue(stockApp.addStock("AAPL", 150.0, 10, 0.2));
    }
}
