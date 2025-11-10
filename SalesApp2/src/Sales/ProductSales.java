package Sales;

public class ProductSales implements IProductSales {
    private int[][] productSales;
    private static final int SALES_LIMIT = 500;

    // Constructor initializes the sales data
    public ProductSales() {
        this.productSales = new int[][] {
            {300, 150, 700}, // Year 1 sales
            {250, 200, 600}  // Year 2 sales
        };
    }

    @Override
    public int[][] getProductSales() {
        return this.productSales;
    }

    @Override
    public int getTotalSales() {
        int total = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public int getSalesOverLimit() {
        int count = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int getSalesUnderLimit() {
        int count = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale < SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int getProductsProcessed() {
        return productSales.length * productSales[0].length; // 2 years * 3 products
    }

    @Override
    public double getAverageSales() {
        int total = getTotalSales();
        int count = getProductsProcessed();
        return (double) total / count;
    }
}
