package challenges.class10;

import challenges.class10.models.PerishableProduct;
import challenges.class10.models.Product;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Product> productList = new ArrayList<>();

        Product pencil = new Product("Pencil", 1.50, 10);
        Product pen = new Product("Pen", 2.75, 5);
        PerishableProduct apple = new PerishableProduct("Apple", 2.49, 1, "01/10/2027");

        productList.add(pencil);
        productList.add(pen);

        System.out.println("List size: " + productList.size());
        System.out.println("First item: " + productList.get(0).getName());
        System.out.println("\n" + productList);
        System.out.println(apple.toString());
    }
}
