package challenges.class11.shape;

import challenges.class11.shape.models.Circle;
import challenges.class11.shape.models.Square;
import challenges.class11.shape.services.Shape;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2.0));
        shapes.add(new Square(3.0));
        shapes.add(new Circle(1.5));

        for (Shape shape : shapes) {
            System.out.printf("%s area: %.2f%n",
                    shape.getClass().getSimpleName(), shape.calculateArea());
        }
    }
}
