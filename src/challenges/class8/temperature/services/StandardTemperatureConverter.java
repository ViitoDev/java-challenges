package challenges.class8.temperature.services;

public class StandardTemperatureConverter implements TemperatureConverter{
    private double fahrenheit;
    private double celcius;

    @Override
    public void celsiusToFahrenheit(int celcius) {
        System.out.println("Celcius    : " + celcius);
        fahrenheit = (celcius * 1.8) + 32;
        System.out.println("Fahrenheit : " + fahrenheit);
    }

    @Override
    public void FahrenheitToCelsius(double fahrenheit) {
        System.out.println("Fahrenheit : " + fahrenheit);
        celcius = (fahrenheit - 32) * 5 / 9;
        System.out.println("Celcius    : " + celcius);
    }
}
