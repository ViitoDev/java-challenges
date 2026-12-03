package challenges.class8.book.models;

import challenges.class8.book.services.Calculable;

public class PhysicalProduct extends Product implements Calculable {
    public PhysicalProduct(double price) {
        super(price);
    }

    @Override
    public double calculateFinalPrice() {
        // Implementation with additional fees for physical products
        return price * 1.05;
    }
}
