package pr09;

public class StockItem {
    public static final int RESERVE = 25;
    private final String code;
    private final String name;
    private final Category category;
    private int quantity;

    public StockItem(String code, String name, Category category, int quantity) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("code");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name");
        if (category == null) throw new IllegalArgumentException("category");
        if (quantity < 0) throw new IllegalArgumentException("quantity");
        this.code = code;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
    }

    public void increase(int q) {
        if (q <= 0) throw new IllegalArgumentException("q");
        quantity += q;
    }

    public void decrease(int q) {
        if (q <= 0) throw new IllegalArgumentException("q");
        if (quantity - q < RESERVE)
            throw new IllegalStateException("below reserve");
        quantity -= q;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public Category getCategory() { return category; }
    public int getQuantity() { return quantity; }
}
