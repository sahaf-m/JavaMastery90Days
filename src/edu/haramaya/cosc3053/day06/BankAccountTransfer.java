
package edu.haramaya.cosc3053.day06;

import edu.haramaya.cosc3053.day05.BankAccount;

public class BankAccountTransfer {

    // TODO 6.1: Implement static transfer method
    public static boolean transfer(
            BankAccount src,
            BankAccount dest,
            double amount) {

        // Validate accounts
        if (src == null || dest == null) {
            return false;
        }

        // Prevent transferring to the same account
        if (src == dest) {
            return false;
        }

        // Validate transfer amount
        if (amount <= 0 || !Double.isFinite(amount)) {
            return false;
        }

        // Withdraw from source account
        boolean withdrawn = src.withdraw(amount);

        if (!withdrawn) {
            return false;
        }

        // Deposit into destination account
        boolean deposited = dest.deposit(amount);

        // Roll back if deposit fails
        if (!deposited) {
            src.deposit(amount);
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        BankAccount acc1 =
                new BankAccount("ACC-101", "Abebe", 500.0);

        BankAccount acc2 =
                new BankAccount("ACC-102", "Kebede", 200.0);

        boolean success = transfer(acc1, acc2, 150.0);

        System.out.println("Transfer Success: " + success);

        System.out.println(
                "ACC-101 Balance: $" + acc1.getBalance()
        );

        System.out.println(
                "ACC-102 Balance: $" + acc2.getBalance()
        );
    }
}
