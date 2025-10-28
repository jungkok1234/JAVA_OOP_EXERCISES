public class Dalinog_OOP_20 {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SA1001", "Alice", 1000.00, 1.5);
        BankAccount ba = new BankAccount("BA2001", "Bob", 500.00);

        System.out.println("Initial accounts:");
        System.out.println(sa);
        System.out.println(ba);

        sa.deposit(250);
        sa.withdraw(100);
        System.out.printf("Savings balance before interest: %.2f%n", sa.getBalance());
        sa.applyInterest(); // applies configured interest
        System.out.printf("Savings balance after interest: %.2f%n", sa.getBalance());

        ba.deposit(150);
        boolean ok = ba.withdraw(800); // should fail (insufficient funds)
        System.out.println("Withdrawal of 800 from Bob successful? " + ok);
        System.out.printf("Bob's balance: %.2f%n", ba.getBalance());
    }
}

class BankAccount {
    private final String accountNumber;
    private final String holderName;
    protected double balance;

    public BankAccount(String accountNumber, String holderName, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) throw new IllegalArgumentException("Account number required");
        this.accountNumber = accountNumber;
        this.holderName = holderName == null ? "" : holderName;
        this.balance = Math.max(0.0, initialBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    public boolean deposit(double amount) {
        if (amount <= 0) return false;
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) return false;
        if (amount > balance) return false;
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format("BankAccount[%s] %s - Balance: %.2f", accountNumber, holderName, balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRatePercent; // annual interest rate in percent

    public SavingsAccount(String accountNumber, String holderName, double initialBalance, double interestRatePercent) {
        super(accountNumber, holderName, initialBalance);
        this.interestRatePercent = Math.max(0.0, interestRatePercent);
    }

    public double getInterestRatePercent() { return interestRatePercent; }
    public void setInterestRatePercent(double rate) { this.interestRatePercent = Math.max(0.0, rate); }

    // Apply interest once (simple interest on current balance)
    public void applyInterest() {
        if (interestRatePercent <= 0) return;
        double interest = balance * (interestRatePercent / 100.0);
        balance += interest;
    }

    @Override
    public String toString() {
        return String.format("SavingsAccount[%s] %s - Balance: %.2f (Interest: %.2f%%)",
                getAccountNumber(), getHolderName(), getBalance(), interestRatePercent);
    }
}
