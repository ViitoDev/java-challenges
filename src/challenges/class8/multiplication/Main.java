package challenges.class8.multiplication;

import challenges.class8.multiplication.services.MultiplicationTable;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MultiplicationTable table = new MultiplicationTable();

        table.showMultiplicationTable(2);
    }
}
