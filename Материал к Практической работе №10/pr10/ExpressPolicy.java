package pr10;

public class ExpressPolicy implements DeliveryPolicy {
    public static final long BASE_COST = 800L;
    public static final long PER_KM = 25L;
    public static final double MAX_WEIGHT = 20.0;

    @Override
    public String getCode() { return "EXPRESS"; }

    @Override
    public boolean canDeliver(double weight) { return weight <= MAX_WEIGHT; }

    @Override
    public long calculateCost(double distanceKm, double weight) {
        return BASE_COST + Math.round(distanceKm * PER_KM * 2);
    }
}