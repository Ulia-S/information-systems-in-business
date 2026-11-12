package pr12;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SelfCheck {
    public static void main(String[] args) {
        SalesAnalyticsService svc = new SalesAnalyticsService();

        List<Sale> data = List.of(
                new Sale("S1", "Ivanov",  "Moscow",  120_000),
                new Sale("S2", "Petrov",  "Moscow",  500_000),
                new Sale("S3", "Ivanov",  "Kazan",    10_000),
                new Sale("S4", "Sidorov", "Moscow", 1_200_000)
        );

        List<Sale> backup = new ArrayList<>(data);
        List<Sale> top = svc.topSales(data, 2);
        Optional<Sale> max = svc.maxSale(data);
        Map<String, Double> totals = svc.totalsByManager(data);
        double avgMsk = svc.averageByRegion(data, "Moscow");
        List<Sale> large = svc.largeSales(data);

        boolean ok = top.size() == 2
                && top.get(0).getId().equals("S4")
                && max.isPresent() && max.get().getId().equals("S4")
                && Math.abs(totals.get("Ivanov") - 130_000) < 1e-6
                && Math.abs(totals.get("Petrov") - 500_000) < 1e-6
                && Math.abs(totals.get("Sidorov") - 1_200_000) < 1e-6
                && Math.abs(avgMsk - (120_000 + 500_000 + 1_200_000) / 3.0) < 1e-6
                && large.size() == 2
                && data.equals(backup);

        // граничные случаи
        ok &= svc.maxSale(List.of()).isEmpty();
        ok &= svc.topSales(null, 5).isEmpty();
        ok &= svc.largeSales(null).isEmpty();
        ok &= svc.isLarge(new Sale("G1", "A", "R", 500_000)) == true;
        ok &= svc.isLarge(new Sale("G2", "A", "R", 499_999.99)) == false;

        System.out.println(ok ? "PASS" : "FAIL  complete TODO methods");
    }
}