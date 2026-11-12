package pr10;

public class SelfCheck {
    public static void main(String[] args) {
        DeliveryService service = new DeliveryService(new DeliveryPolicyFactory());
        boolean ok = true;

        // 10 км, 5 кг: 300 + 10*25 = 550
        ok &= service.calculate("STANDARD", 10, 5) == 550L;
        // 10 км: 800 + 10*25*2 = 1300
        ok &= service.calculate("EXPRESS", 10, 5) == 1300L;
        // PICKUP: 200
        ok &= service.calculate("PICKUP", 100, 1) == 200L;
        // DRONE 4 км: 500 + 4*25 = 600
        ok &= service.calculate("DRONE", 4, 3) == 600L;

        try {
            service.calculate("TELEPORT", 5, 1);
            ok = false;
        } catch (DeliveryException e) {}

        try {
            service.calculate("DRONE", 5, 10);
            ok = false;
        } catch (DeliveryException e) {}

        System.out.println(ok ? "PASS" : "FAIL");
    }
}