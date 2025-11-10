package ProductSales;

/**
 * Implementation of the Product interface to calculate sales data.
 */
public class ProductSales implements Product {

    /**
     * Calculate the total sales from the product sales data.
     * 
     * @param productSales 2D array of product sales data
     * @return Total sales value
     */
    @Override
    public int TotalSales(int[][] productSales) {
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    /**
     * Calculate the average sales from the product sales data.
     * 
     * @param productSales 2D array of product sales data
     * @return Average sales value
     */
    @Override
    public double AverageSales(int[][] productSales) {
        int total = TotalSales(productSales);
        int count = 0;
        for (int[] year : productSales) {
            count += year.length;
        }
        return (double) total / count;
    }

    /**
     * Calculate the maximum sale from the product sales data.
     * 
     * @param productSales 2D array of product sales data
     * @return Maximum sale value
     */
    @Override
    public int MaxSale(int[][] productSales) {
        int max = Integer.MIN_VALUE;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > max) {
                    max = sale;
                }
            }
        }
        return max;
    }

    /**
     * Calculate the minimum sale from the product sales data.
     * 
     * @param productSales 2D array of product sales data
     * @return Minimum sale value
     */
    @Override
    public int MinSale(int[][] productSales) {
        int min = Integer.MAX_VALUE;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < min) {
                    min = sale;
                }
            }
        }
        return min;
    }
}