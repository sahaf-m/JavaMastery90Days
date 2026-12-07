
package edu.haramaya.cosc3053.day07;

import edu.haramaya.cosc3053.day05.BankAccount;
import edu.haramaya.cosc3053.day06.BankAccountTransfer;

public class RefactoringEngine {

    // TODO 7.1: Review previous Java concepts

    // TODO 7.2: Clean account lookup method
    public static BankAccount findAccount(
            BankAccount[] accounts,
            String accountNumber) {

        if (accounts == null || accountNumber == null
                || accountNumber.isBlank()) {
            return null;
        }

        for (BankAccount account : accounts) {

            if (account != null &&
                    account.getAccountNumber()
                            .equals(accountNumber)) {
                return account;
            }
        }

        return null;
    }

    // Clean and validated transfer method
    public static boolean transferSafely(
            BankAccount[] accounts,
            String sourceAccount,
            String destinationAccount,
            double amount) {

        if (accounts == null ||
                sourceAccount == null ||
                destinationAccount == null ||
                sourceAccount.equals(destinationAccount) ||
                amount <= 0 ||
                !Double.isFinite(amount)) {
            return false;
        }

        BankAccount source =
                findAccount(accounts, sourceAccount);

        BankAccount destination =
                findAccount(accounts, destinationAccount);

        if (source == null || destination == null) {
            return false;
        }

        return BankAccountTransfer.transfer(
                source, destination, amount
        );
    }

    public static void main(String[] args) {

        BankAccount account1 =
                new BankAccount("ACC-101", "Abebe", 500.00);

        BankAccount account2 =
                new BankAccount("ACC-102", "Kebede", 200.00);

        BankAccount account3 =
                new BankAccount("ACC-103", "Almaz", 300.00);

        BankAccount[] accounts = {
                account1, account2, account3
        };

        System.out.println("=== ACCOUNT LOOKUP ===");

        BankAccount found =
                findAccount(accounts, "ACC-102");

        if (found != null) {
            System.out.println(
                    "Found: " + found.getAccountHolder()
            );
        } else {
            System.out.println("Account not found.");
        }

        System.out.println("\n=== SAFE TRANSFER ===");

        boolean result = transferSafely(
                accounts,
                "ACC-101",
                "ACC-102",
                100.00
        );

        System.out.println("Transfer completed: " + result);

        System.out.println("\n=== ACCOUNT BALANCES ===");

        for (BankAccount account : accounts) {
            System.out.println(
                    account.getAccountNumber()
                            + " | "
                            + account.getAccountHolder()
                            + " | $"
                            + account.getBalance()
            );
        }

        System.out.println(
                "\n=== DAY 07 WEEKLY REFACTORING & CATCH-UP COMPLETED ==="
        );
    }
}
