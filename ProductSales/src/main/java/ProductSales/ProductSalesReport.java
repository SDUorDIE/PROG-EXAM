package ProductSales;

public class ProductSalesReport {
    public static void main(String[] args) {
        //Two-dimensional array 
        int[][] salesData = {
            {300, 150, 700},  // Year 1
            {250, 200, 600}   // Year 2
        };

        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(salesData);
        double average = ps.AverageSales(salesData);
        int max = ps.MaxSale(salesData);
        int min = ps.MinSale(salesData);

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("-----------------------------");
        System.out.println("Total Sales: " + total);
        System.out.printf("Average Sales: %.2f\n", average);
        System.out.println("Maximum Sale: " + max);
        System.out.println("Minimum Sale: " + min);
    }
}