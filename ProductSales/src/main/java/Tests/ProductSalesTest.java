package Tests;

import ProductSales.ProductSales;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

//Unit tests for the ProductSales class Verifies total, average, maximum and minimum sales calculations.

public class ProductSalesTest {

    private ProductSales ps;
    private int[][] salesData;

    @Before
    public void setUp() {
        ps = new ProductSales();
        salesData = new int[][] {
            {300, 150, 700}, // Year 1
            {250, 200, 600}  // Year 2
        };
    }

    @Test
    public void CalculateTotalSales_ReturnsTotalSales() {
        int expected = 2200;
        int actual = ps.TotalSales(salesData);
        assertEquals("Total sales should be 2200", expected, actual);
    }

    @Test
    public void AverageSales_ReturnsAverageProductSales() {
        double expected = 366.67;
        double actual = ps.AverageSales(salesData);
        assertEquals("Average sales should be approximately 366.67", expected, actual, 0.01);
    }

    @Test
    public void MaxSale_ReturnsMaximumSale() {
        int expected = 700;
        int actual = ps.MaxSale(salesData);
        assertEquals("Maximum sale should be 700", expected, actual);
    }

    @Test
    public void MinSale_ReturnsMinimumSale() {
        int expected = 150;
        int actual = ps.MinSale(salesData);
        assertEquals("Minimum sale should be 150", expected, actual);
    }
}