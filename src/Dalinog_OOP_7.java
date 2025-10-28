import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Dalinog_OOP_7 {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account a1 = new Account("A001", "Alice", 1000.00);
        Account a2 = new Account("A002", "Bob", 500.00);

        bank.addAccount(a1);
        bank.addAccount(a2);

        System.out.println("Initial accounts:");
        bank.listAccounts();

        bank.deposit("A001", 250.00);
        bank.withdraw("A002", 100.00);

        System.out.println("\nAfter transactions:");
        bank.listAccounts();

        System.out.println("\nRemoving account A002:");
        boolean removed = bank.removeAccountByNumber("A002");
        System.out.println("Removed: " + removed);

        System.out.println("\nFinal accounts:");
        bank.listAccounts();
    }
}

class Account {
    private final String accountNumber;
    private String ownerName;
    private double balance;

    public Account(String accountNumber, String ownerName, double initialBalance) {
        if (accountNumber == null || accountNumber.isEmpty()) throw new IllegalArgumentException("Account number required");
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = Math.max(0.0, initialBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("Account[%s] Owner: %s, Balance: %.2f", accountNumber, ownerName, balance);
    }
}


class Bank {
    private final List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        if (account == null) return;
        // avoid duplicate account numbers
        if (findByNumber(account.getAccountNumber()) != null) return;
        accounts.add(account);
    }

    public boolean removeAccountByNumber(String accountNumber) {
        if (accountNumber == null) return false;
        Iterator<Account> it = accounts.iterator();
        while (it.hasNext()) {
            if (accountNumber.equals(it.next().getAccountNumber())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public Account findByNumber(String accountNumber) {
        if (accountNumber == null) return null;
        for (Account a : accounts) {
            if (accountNumber.equals(a.getAccountNumber())) return a;
        }
        return null;
    }

    public boolean deposit(String accountNumber, double amount) {
        Account a = findByNumber(accountNumber);
        if (a == null) return false;
        return a.deposit(amount);
    }

    public boolean withdraw(String accountNumber, double amount) {
        Account a = findByNumber(accountNumber);
        if (a == null) return false;
        return a.withdraw(amount);
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank.");
            return;
        }
        for (Account a : accounts) {
            System.out.println(a);
        }
    }
}
