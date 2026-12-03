package challenges.class8.book;

import challenges.class8.book.models.Book;
import challenges.class8.book.models.PhysicalProduct;

public class Main {
    public static void main(String[] args) {
        Book book = new Book(100.0, "Robert C. Martin");
        PhysicalProduct physicalProduct = new PhysicalProduct(100.0);

        System.out.printf("Book (%s) final price: %.2f%n", book.getAuthor(), book.calculateFinalPrice());
        System.out.printf("Physical product final price: %.2f%n", physicalProduct.calculateFinalPrice());
    }
}
