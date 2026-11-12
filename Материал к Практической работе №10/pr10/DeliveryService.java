package pr10;

public class DeliveryService {
    private final DeliveryPolicyFactory factory;

    public DeliveryService(DeliveryPolicyFactory factory) {
        this.factory = factory;
    }

    public long calculate(String type, double distanceKm, double weight) {
        if (distanceKm < 0 || weight < 0) {
            throw new DeliveryException("Некорректные параметры доставки");
        }
        DeliveryPolicy policy = factory.create(type);
        if (!policy.canDeliver(weight)) {
            throw new DeliveryException("Доставка невозможна: слишком большой вес для " + policy.getCode());
        }
        return policy.calculateCost(distanceKm, weight);
    }
}