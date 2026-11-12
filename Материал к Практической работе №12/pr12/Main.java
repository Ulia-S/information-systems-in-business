package pr12;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Sale> sales = List.of(
                new Sale("S1", "Ivanov",  "Moscow",  120_000),
                new Sale("S2", "Petrov",  "Moscow",  500_000),
                new Sale("S3", "Ivanov",  "Kazan",    10_000),
                new Sale("S4", "Sidorov", "Moscow", 1_200_000)
        );
        SalesAnalyticsService svc = new SalesAnalyticsService();
        System.out.println("Top-2: " + svc.topSales(sales, 2));
        System.out.println("Max: " + svc.maxSale(sales));
        System.out.println("Totals: " + svc.totalsByManager(sales));
        System.out.println("Avg Moscow: " + svc.averageByRegion(sales, "Moscow"));
    }
}