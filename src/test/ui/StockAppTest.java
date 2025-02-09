package ui;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class StockAppTest {
    private StockApp stockApp;

    @BeforeEach
    public void runBefore() {
        stockApp = new StockApp(true);
    }

    @Test
    public void testAddStock() {
        assertFalse(stockApp.addStock("", 1, 1, 0));
        assertFalse(stockApp.addStock("Stable", 1, 1, 0));
        assertFalse(stockApp.addStock("e", 0, 1, 0));
        assertFalse(stockApp.addStock("e", 1, 0, 0));
        assertFalse(stockApp.addStock("e", -1, 1, 0));
        assertFalse(stockApp.addStock("e", 1, -1, 0));
        assertFalse(stockApp.addStock("e", 1, 1, 0.31));
        assertFalse(stockApp.addStock("e", 1, 1, -1));
        assertTrue(stockApp.addStock("AAPL", 150.0, 10, 0.2));
    }
}
