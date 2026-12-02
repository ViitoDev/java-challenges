package challenges.class8.room.services;

public class RectangularRoomCalculator implements GeometricCalculation{

    @Override
    public double calculateArea(double heigh, double width) {
        return (heigh * width);
    }

    @Override
    public double calculatePerimeter(double heigh, double width) {
        return (heigh * 2) + (width * 2);
    }
}
