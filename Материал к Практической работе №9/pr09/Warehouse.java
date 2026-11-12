package pr09;

import java.util.*;

public class Warehouse {
    private final Map<String, StockItem> items = new HashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    public void addItem(StockItem item) {
        Objects.requireNonNull(item);
        if (items.putIfAbsent(item.getCode(), item) != null)
            throw new IllegalStateException("duplicate code " + item.getCode());
    }

    public void receive(String code, int q) {
        StockItem item = require(code);
        item.increase(q);
        movements.add(new StockMovement(code, +q));
    }

    public void issue(String code, int q) {
        StockItem item = require(code);
        item.decrease(q);
        movements.add(new StockMovement(code, -q));
    }

    public List<StockItem> findByCategory(Category c) {
        if (c == null) throw new IllegalArgumentException("category");
        List<StockItem> result = new ArrayList<>();
        for (StockItem it : items.values()) {
            if (it.getCategory() == c) result.add(it);
        }
        return List.copyOf(result);
    }

    public Map<Category, Integer> totalsByCategory() {
        Map<Category, Integer> totals = new EnumMap<>(Category.class);
        for (StockItem it : items.values()) {
            totals.merge(it.getCategory(), it.getQuantity(), Integer::sum);
        }
        return Map.copyOf(totals);
    }

    public Set<String> getCodes() { return Set.copyOf(items.keySet()); }
    public List<StockMovement> getMovements() { return List.copyOf(movements); }

    private StockItem require(String code) {
        StockItem it = items.get(code);
        if (it == null) throw new IllegalArgumentException("unknown code " + code);
        return it;
    }
}