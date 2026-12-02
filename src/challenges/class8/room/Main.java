package challenges.class8.room;

import challenges.class8.room.services.RectangularRoomCalculator;

public class Main {
    public static void main(String[] args) {
        RectangularRoomCalculator room = new RectangularRoomCalculator();

        System.out.println(room.calculateArea(10, 20));
        System.out.println(room.calculatePerimeter(10,20));
    }
}
