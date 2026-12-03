package challenges.class8.sellable.services;

public interface Sellable {
    double calculateTotalPrice(int quantity);

    void applyDiscount(double discountPercentage);
}
