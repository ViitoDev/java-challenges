package challenges.class8.conversor;

import challenges.class8.conversor.services.CurrencyConverter;

public class Main {
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        converter.setDollarValue(5.59);

        double result = converter.convertDollarReal(1);
        System.out.println("Amount in reais: R$ " + result);
    }
}
