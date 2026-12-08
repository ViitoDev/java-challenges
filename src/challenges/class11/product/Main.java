package challenges.class11.product;

import challenges.class11.product.models.Product;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Pencil", 1.50));
        products.add(new Product("Notebook", 12.90));
        products.add(new Product("Backpack", 89.99));

        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }

        double average = total / products.size();
        System.out.printf("Average price: %.2f%n", average);
    }
}
