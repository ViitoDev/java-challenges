package challenges.class8.sellable.models;

import challenges.class8.sellable.services.Sellable;

public class Product implements Sellable {
    private String name;
    private double unitPrice;

    public Product(String name, double unitPrice) {
        this.name = name;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    @Override
    public double calculateTotalPrice(int quantity) {
        return unitPrice * quantity;
    }

    @Override
    public void applyDiscount(double discountPercentage) {
        unitPrice -= unitPrice * (discountPercentage / 100.0);
    }
}
