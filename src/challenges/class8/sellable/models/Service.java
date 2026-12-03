package challenges.class8.sellable.models;

import challenges.class8.sellable.services.Sellable;

public class Service implements Sellable {
    private String description;
    private double hourlyRate;

    public Service(String description, double hourlyRate) {
        this.description = description;
        this.hourlyRate = hourlyRate;
    }

    public String getDescription() {
        return description;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    @Override
    public double calculateTotalPrice(int quantity) {
        return hourlyRate * quantity;
    }

    @Override
    public void applyDiscount(double discountPercentage) {
        hourlyRate -= hourlyRate * (discountPercentage / 100.0);
    }
}
