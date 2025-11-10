public class ProductSalesReport {
    public static void main(String[] args) {
        int[][] sales = {
            {300, 150, 700, 250}, // year 1
            {200, 600, 0, 0}      // year 2
        };

        ProductSales ps = new ProductSales();

        int total = ps.TotalSales(sales);
        double average = ps.AverageSales(sales);
        int max = ps.MaxSale(sales);
        int min = ps.MinSale(sales);

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("-----------------------------");
        System.out.println("Total Sales: " + total);
        System.out.println("Average Sales: " + average);
        System.out.println("Maximum Sale: " + max);
        System.out.println("Minimum Sale: " + min);
    }
}


