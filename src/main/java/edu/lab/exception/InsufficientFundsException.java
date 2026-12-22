package edu.lab.exception;
public class InsufficientFundsException extends BankException {
    private final double balance, requested;
    public InsufficientFundsException(double balance, double requested) {
        super(String.format("Insufficient funds: balance %.2f, requested %.2f", balance, requested));
        this.balance = balance;
        this.requested = requested;
    }
    public double getShortfall() { return requested - balance; }
}
