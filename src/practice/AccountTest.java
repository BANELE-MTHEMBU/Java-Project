package practice;

import java.util.Scanner;

public class AccountTest {
    String name;
    double balance;
    double withdraw;

    public AccountTest(String name, double balance, double withdraw) {
        this.name = name;
        this.withdraw = withdraw;
        if (balance >= 0.0) {
            this.balance = balance;
        }

    }
    public void setWithdrawAmount(double withdraw) {
        this.withdraw = withdraw;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void depositAmount(double depositAmount) {
        if (balance >= 0.0) {
            this.balance += depositAmount;
        }
    }

    public double getWithdrawAmount() {
        return withdraw;
    }

    public double getBalance() {
        return balance;
    }

    public String getName(){
        return name;
    }

    public static void  main(String[] args) {
        Scanner input = new Scanner(System.in);
        AccountTest account = new AccountTest("Baila", 500.93333, 0.0);

        System.out.printf("The name of the account holder is: %s%n", account.getName());
        System.out.printf("The balance of the account is: $%.2f%n", account.getBalance());

        System.out.printf("Enter the amount you want to deposit: ");
        double theDepositAmount = input.nextDouble();
        account.depositAmount(theDepositAmount);
        System.out.printf("The balance of the account is $%.2f%n", account.getBalance());

    }
}
