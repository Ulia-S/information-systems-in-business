package pr09;

import java.util.*;

public class WarehouseService {
    private final Warehouse warehouse;
    public WarehouseService(Warehouse warehouse) { this.warehouse = Objects.requireNonNull(warehouse); }

    public void registerItem(StockItem item) { warehouse.addItem(item); }
    public void receive(String code, int q) { warehouse.receive(code, q); }
    public void issue(String code, int q) { warehouse.issue(code, q); }
    public List<StockItem> findByCategory(Category c) { return warehouse.findByCategory(c); }
    public Map<Category, Integer> totalsByCategory() { return warehouse.totalsByCategory(); }
}