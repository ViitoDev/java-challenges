package challenges.class8.conversor.services;

public class CurrencyConverter implements FinancialConversion {
    private double dollarValue;

    public double getDollarValue() {
        return dollarValue;
    }

    public void setDollarValue(double dollarValue) {
        this.dollarValue = dollarValue;
    }

    @Override
    public double convertDollarReal(double dollarAmount) {
        return dollarAmount * dollarValue;
    }
}
