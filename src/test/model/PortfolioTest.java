package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PortfolioTest {
    private Portfolio portfolio;
    private static double INITIAL_BALANCE = 100.00;
    private Stock s1;
    private Stock s2;
    private Stock s3;

    @BeforeEach
    public void runBefore() {
        portfolio = new Portfolio(INITIAL_BALANCE);
        s1 = new Stock("abc", 1, 100, 0);
        s2 = new Stock("bcd", 3, 50, 5);
        s3 = new Stock("cde", 1000, 20, 5);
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
        assertFalse(portfolio.getStockList().containsKey("abc"));
        portfolio.buyStock(s1, 5);
        assertTrue(portfolio.getStockList().containsKey("abc"));
        assertEquals(portfolio.getStockList().get("abc"), 5);
        portfolio.buyStock(s2, 7);
        assertTrue(portfolio.getStockList().containsKey("bcd"));
        assertEquals(portfolio.getStockList().get("bcd"), 7);
        portfolio.buyStock(s1, 8);
        assertTrue(portfolio.getStockList().containsKey("abc"));
        assertEquals(portfolio.getStockList().get("abc"), 13);
        portfolio.buyStock(s1, 100); // Not enough stocks left
        assertEquals(portfolio.getStockList().get("abc"), 13);
        portfolio.buyStock(s1, 85); // Not enough money
        assertEquals(portfolio.getStockList().get("abc"), 13);
        portfolio.buyStock(s3, 85); // Not enough stocks
        assertFalse(portfolio.getStockList().containsKey("cde"));
        portfolio.buyStock(s3, 20); // Not enough stocks
        assertFalse(portfolio.getStockList().containsKey("cde"));
    }

    @Test
    public void testSellStock() {
        portfolio.buyStock(s1, 5);
        portfolio.sellStock(s1, 5);
        assertFalse(portfolio.getStockList().containsKey("abc"));
        portfolio.buyStock(s2, 7);
        portfolio.sellStock(s2, 1);
        assertTrue(portfolio.getStockList().containsKey("bcd"));
        assertEquals(portfolio.getStockList().get("bcd"), 6);
        portfolio.sellStock(s2, 7);
        assertEquals(portfolio.getStockList().get("bcd"), 6);
    }
}
