
package edu.haramaya.cosc3053.day05;

public class BankAccount {

    // TODO 5.1: Private encapsulated fields
    private final String accountNumber;
    private String accountHolder;
    private double balance;

    private static final double MINIMUM_BALANCE = 25.00;

    // TODO 5.2: Three-argument constructor
    public BankAccount(String accountNumber,
                       String accountHolder,
                       double initialDeposit) {

        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Account number cannot be empty."
            );
        }

        if (accountHolder == null || accountHolder.isBlank()) {
            throw new IllegalArgumentException(
                    "Account holder cannot be empty."
            );
        }

        if (initialDeposit < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                    "Initial deposit must be at least $25.00."
            );
        }

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialDeposit;
    }

    // TODO 5.3: Deposit method
    public boolean deposit(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println(
                    "[REJECTED] Invalid deposit amount."
            );
            return false;
        }

        balance += amount;

        System.out.printf(
                "[SUCCESS] Deposited $%.2f -> New Balance: $%.2f%n",
                amount, balance
        );

        return true;
    }

    // TODO 5.4: Withdraw method
    public boolean withdraw(double amount) {

        if (amount <= 0 || !Double.isFinite(amount)) {
            System.out.println(
                    "[REJECTED] Invalid withdrawal amount."
            );
            return false;
        }

        if (balance - amount < MINIMUM_BALANCE) {

            System.out.printf(
                    "[REJECTED] Withdrawal of $%.2f denied: "
                            + "Remaining balance ($%.2f) would fall below "
                            + "$%.2f minimum balance requirement.%n",
                    amount,
                    balance - amount,
                    MINIMUM_BALANCE
            );

            return false;
        }

        balance -= amount;

        System.out.printf(
                "[SUCCESS] Withdrew $%.2f -> New Balance: $%.2f%n",
                amount, balance
        );

        return true;
    }

    // Getter methods
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Main method
    public static void main(String[] args) {

        BankAccount acc = new BankAccount(
                "ACC-101",
                "Abebe Bekele",
                500.00
        );

        acc.deposit(150.00);

        acc.withdraw(100.00);

        acc.withdraw(600.00);

        System.out.println("\n--- Account Information ---");
        System.out.println("Account Number: " + acc.getAccountNumber());
        System.out.println("Account Holder: " + acc.getAccountHolder());
        System.out.printf("Final Balance: $%.2f%n", acc.getBalance());
    }
}
