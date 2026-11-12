package pr12;

import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalyticsService {

    public static final double LARGE_DEAL_LIMIT = 500_000.0;

    public boolean isLarge(Sale s) {
        return s != null && s.getAmount() >= LARGE_DEAL_LIMIT;
    }

    public List<Sale> topSales(List<Sale> sales, int n) {
        if (sales == null || n <= 0) return List.of();
        Comparator<Sale> cmp = Comparator
                .comparingDouble(Sale::getAmount).reversed()
                .thenComparing(Sale::getManager);
        return sales.stream()
                .filter(Objects::nonNull)
                .sorted(cmp)
                .limit(n)
                .collect(Collectors.toList());
    }

    public Optional<Sale> maxSale(List<Sale> sales) {
        if (sales == null) return Optional.empty();
        return sales.stream()
                .filter(Objects::nonNull)
                .max(Comparator.comparingDouble(Sale::getAmount));
    }

    public Map<String, Double> totalsByManager(List<Sale> sales) {
        if (sales == null) return Map.of();
        return sales.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        Sale::getManager,
                        TreeMap::new,
                        Collectors.summingDouble(Sale::getAmount)));
    }

    public double averageByRegion(List<Sale> sales, String region) {
        if (sales == null || region == null) return 0.0;
        return sales.stream()
                .filter(Objects::nonNull)
                .filter(s -> region.equals(s.getRegion()))
                .mapToDouble(Sale::getAmount)
                .average()
                .orElse(0.0);
    }

    public List<Sale> largeSales(List<Sale> sales) {
        if (sales == null) return List.of();
        return sales.stream()
                .filter(Objects::nonNull)
                .filter(this::isLarge)
                .collect(Collectors.toList()); 
    }
}