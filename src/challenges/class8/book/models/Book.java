package challenges.class8.book.models;

import challenges.class8.book.services.Calculable;

public class Book extends Product implements Calculable {
    private String author;

    public Book(double price, String author) {
        super(price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public double calculateFinalPrice() {
        return price * 0.9;
    }
}
