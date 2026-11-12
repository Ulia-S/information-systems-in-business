package pr10;

public class PickupPolicy implements DeliveryPolicy {
    public static final long BASE_COST = 200L;
    public static final double MAX_WEIGHT = 50.0;

    @Override
    public String getCode() { return "PICKUP"; }

    @Override
    public boolean canDeliver(double weight) { return weight <= MAX_WEIGHT; }

    @Override
    public long calculateCost(double distanceKm, double weight) {
        return BASE_COST;
    }
}