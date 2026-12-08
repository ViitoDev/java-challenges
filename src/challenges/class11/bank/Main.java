package challenges.class11.bank;

import challenges.class11.bank.models.BankAccount;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount("1001-1", 1500.00));
        accounts.add(new BankAccount("1002-2", 8320.50));
        accounts.add(new BankAccount("1003-3", 430.75));

        BankAccount highest = accounts.get(0);
        for (BankAccount account : accounts) {
            if (account.getBalance() > highest.getBalance()) {
                highest = account;
            }
        }

        System.out.println("Account with highest balance: " + highest);
    }
}
