package edu.lab.exception;
public class InvalidAmountException extends IllegalArgumentException {
    public InvalidAmountException(double amount) {
        super("Amount must be positive but was " + amount);
    }
}
