package pr10;

import java.util.List;

public class DeliveryPolicyFactory {
    private final List<DeliveryPolicy> policies;

    public DeliveryPolicyFactory() {
        this.policies = List.of(
                new PickupPolicy(),
                new StandardPolicy(),
                new ExpressPolicy(),
                new DronePolicy()
        );
    }

    public DeliveryPolicy create(String code) {
        if (code == null) {
            throw new DeliveryException("Тип доставки не задан");
        }
        for (DeliveryPolicy p : policies) {
            if (p.getCode().equalsIgnoreCase(code)) {
                return p;
            }
        }
        throw new DeliveryException("Неизвестный тип доставки: " + code);
    }
}