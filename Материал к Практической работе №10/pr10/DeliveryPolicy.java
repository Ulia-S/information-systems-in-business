package pr10;

public interface DeliveryPolicy {
    String getCode();
    boolean canDeliver(double weight);
    long calculateCost(double distanceKm, double weight);
}