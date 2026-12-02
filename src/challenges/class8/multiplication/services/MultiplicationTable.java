package challenges.class8.multiplication.services;

public class MultiplicationTable implements Table{

    @Override
    public void showMultiplicationTable(int numberTable) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(numberTable + " x " + i + " = " + (numberTable * i));
        }
    }
}
