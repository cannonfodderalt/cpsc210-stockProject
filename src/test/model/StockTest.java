package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StockTest {
    private Stock s1;
    private Stock s2;

    @BeforeEach
    public void runBefore() {
        s1 = new Stock("a", 10.0, 100, 0.05);
        s2 = new Stock("b", 50.0, 150, 0.10);
    }

    @Test
    public void testConstructor() {
        assertTrue(s1.getName().equals("a"));
        assertEquals(10.00, s1.getPrice());
        assertEquals(100, s1.getShares());
        assertEquals(0.05, s1.getVolatility());
    }

    @Test
    public void testSetPrice() {
        s1.setPrice(50.50);
        assertEquals(s1.getPrice(), 50.50);
        s1.setPrice(30.27);
        assertEquals(s1.getPrice(), 30.27);
    }

    @Test
    public void testRandomPrice() {
        s1.randomPrice();
        assertEquals(10 + (10 * s1.getRandom()), s1.getPrice(), 0.01);
        
        s2.randomPrice();
        assertEquals(50 + (50 * s2.getRandom()), s2.getPrice(), 0.01);
    }
}
