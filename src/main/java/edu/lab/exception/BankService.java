package edu.lab.exception;
import java.util.HashMap;
import java.util.Map;
public class BankService {
    private final Map<String, Account> accounts = new HashMap<>();
    public void addAccount(Account account) { accounts.put(account.getId(), account); }
    public Account find(String id) throws AccountNotFoundException {
        Account acc = accounts.get(id);
        if (acc == null) throw new AccountNotFoundException(id);
        return acc;
    }
    public void transfer(String from, String to, double amount)
            throws AccountNotFoundException, TransferFailedException {
        Account source = find(from);
        Account target = find(to);
        try {
            source.withdraw(amount);
            target.deposit(amount);
        } catch (InsufficientFundsException e) {
            throw new TransferFailedException("Transfer from " + from + " to " + to + " failed", e);
        }
    }
}
