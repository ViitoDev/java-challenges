package challenges.class8.sellable;

import challenges.class8.sellable.models.Product;
import challenges.class8.sellable.models.Service;

public class Main {
    public static void main(String[] args) {
        Product product = new Product("Mechanical Keyboard", 250.0);
        product.applyDiscount(10.0);
        System.out.printf("Product: %s | Total (3 units): %.2f%n",
                product.getName(), product.calculateTotalPrice(3));

        Service service = new Service("Software Consulting", 150.0);
        service.applyDiscount(20.0);
        System.out.printf("Service: %s | Total (5 hours): %.2f%n",
                service.getDescription(), service.calculateTotalPrice(5));
    }
}
