package pr09;

public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = false;
        try {
            Warehouse w = new Warehouse();
            w.addItem(new StockItem("A1", "ThinkPad", Category.LAPTOP, 100));
            w.receive("A1", 10);
            w.issue("A1", 50);
            ok = w.findByCategory(Category.LAPTOP).size() == 1
                    && w.findByCategory(Category.LAPTOP).get(0).getQuantity() == 60;
        } catch (Exception e) {
            System.out.println("FAIL exception " + e.getMessage());
        }
        System.out.println(ok ? "PASS" : "FAIL  complete TODO methods");
    }
}