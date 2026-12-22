package edu.lab.exception;
public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();
        bank.addAccount(new Account("A1", 100.0));
        bank.addAccount(new Account("A2", 50.0));

        try {
            bank.find("A1").withdraw(50.0);
            System.out.println("Withdraw 50 OK. New balance: " + bank.find("A1").getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("InsufficientFunds: " + e.getMessage());
        } catch (BankException e) {
            System.out.println("BankException: " + e.getMessage());
        }

        Account temp = new Account("T1", 100.0);
        try {
            temp.withdraw(130.0);
        } catch (InsufficientFundsException e) {
            System.out.printf("Caught InsufficientFundsException | Shortfall: %.2f%n", e.getShortfall());
        }

        try {
            bank.find("X99");
        } catch (AccountNotFoundException e) {
            System.out.println("Caught AccountNotFoundException: " + e.getMessage());
        }

        try {
            bank.transfer("A1", "A2", 500.0);
        } catch (TransferFailedException e) {
            System.out.println("Caught TransferFailedException: " + e.getMessage());
            System.out.println("Root cause: " + e.getCause().getMessage());
        } catch (BankException e) {
            System.out.println("BankException: " + e.getMessage());
        }

        try {
            bank.find("A1").deposit(-5.0);
        } catch (InvalidAmountException e) {
            System.out.println("Caught InvalidAmountException: " + e.getMessage());
        } catch (BankException e) {
            System.out.println("BankException: " + e.getMessage());
        }
    }
}