package edu.lab.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {
    @Test
    void withdrawValidAmountUpdatesBalance() throws InsufficientFundsException {
        Account acc = new Account("A1", 100.0);
        acc.withdraw(50.0);
        assertEquals(50.0, acc.getBalance(), 0.001);
    }
    @Test
    void withdrawTooMuchThrowsInsufficientFundsWithShortfall() {
        Account acc = new Account("A1", 100.0);
        InsufficientFundsException ex = assertThrows(
            InsufficientFundsException.class, () -> acc.withdraw(130.0));
        assertEquals(30.0, ex.getShortfall(), 0.001);
    }
    @Test
    void findMissingAccountThrowsAccountNotFound() {
        BankService bank = new BankService();
        assertThrows(AccountNotFoundException.class, () -> bank.find("X99"));
    }
    @Test
    void transferTooMuchWrapsCause() {
        BankService bank = new BankService();
        bank.addAccount(new Account("A1", 100.0));
        bank.addAccount(new Account("A2", 50.0));
        TransferFailedException ex = assertThrows(
            TransferFailedException.class, () -> bank.transfer("A1", "A2", 500.0));
        assertInstanceOf(InsufficientFundsException.class, ex.getCause());
    }
    @Test
    void depositNegativeThrowsInvalidAmount() {
        Account acc = new Account("A1", 100.0);
        assertThrows(InvalidAmountException.class, () -> acc.deposit(-5.0));
    }
}