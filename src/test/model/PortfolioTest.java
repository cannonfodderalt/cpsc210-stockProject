package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PortfolioTest {
    private Portfolio portfolio;
    private static double INITIAL_BALANCE = 100.00;
    private Stock s1;
    private Stock s2;

    @BeforeEach
    public void runBefore() {
        portfolio = new Portfolio(INITIAL_BALANCE);
        s1 = new Stock("a", 20, 100, 0);
        s1 = new Stock("b", 30, 50, 5);
    }

    @Test
    public void testConstructor() {
        assertEquals(INITIAL_BALANCE, portfolio.getBalance());
        assertTrue(portfolio.getStockList().isEmpty());
    }

    @Test
    public void testIncreaseBalance() {
        portfolio.increaseBalance(50.53);
        assertEquals(150.53, portfolio.getBalance());
        portfolio.increaseBalance(0.47);
        assertEquals(151.00, portfolio.getBalance());
    }

    @Test
    public void testDecreaseBalance() {
        portfolio.decreaseBalance(50.53);
        assertEquals(49.47, portfolio.getBalance());
        portfolio.decreaseBalance(0.47);
        assertEquals(49.00, portfolio.getBalance());
    }

    @Test
    public void testBuyStock() {
        portfolio.buyStock(s1, 5);
        assertTrue(portfolio.getStockList().containsKey("a") && portfolio.getStockList().get("a") == 5);
        portfolio.buyStock(s2, 7);
        assertTrue(portfolio.getStockList().containsKey("b") && portfolio.getStockList().get("a") == 7);
        portfolio.buyStock(s1, 8);
        assertTrue(portfolio.getStockList().containsKey("a") && portfolio.getStockList().get("a") == 13);
    }

    @Test
    public void testSellStock() {
        portfolio.buyStock(s1, 5);
        portfolio.sellStock(s1, 5);
        assertFalse(portfolio.getStockList().containsKey("a"));
        portfolio.buyStock(s2, 7);
        portfolio.sellStock(s2, 1);
        assertTrue(portfolio.getStockList().containsKey("b") && portfolio.getStockList().get("a") == 6);
    }
}
