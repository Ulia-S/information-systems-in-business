package pr10;

public class StandardPolicy implements DeliveryPolicy {
    public static final long BASE_COST = 300L;
    public static final long PER_KM = 25L;
    public static final double MAX_WEIGHT = 100.0;

    @Override
    public String getCode() { return "STANDARD"; }

    @Override
    public boolean canDeliver(double weight) { return weight <= MAX_WEIGHT; }

    @Override
    public long calculateCost(double distanceKm, double weight) {
        return BASE_COST + Math.round(distanceKm * PER_KM);
    }
}