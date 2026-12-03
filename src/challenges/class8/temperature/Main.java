package challenges.class8.temperature;

import challenges.class8.temperature.services.StandardTemperatureConverter;

public class Main {
    public static void main(String[] args) {
        StandardTemperatureConverter converter = new StandardTemperatureConverter();

        converter.celsiusToFahrenheit(20);
        System.out.println("------------------");
        converter.FahrenheitToCelsius(68);
    }
}
