
package edu.haramaya.cosc3053.day08;

public class PaymentGatewayDemo {

    // Interface: defines the payment contract
    public interface Payable {

        boolean processPayment(double amount);

        String getReceipt();

        default void logTrace(double amount) {
            System.out.println(
                    "[AUDIT] Processing payment: $" + amount);
        }
    }

    // Abstract class: provides shared implementation
    public static abstract class AbstractGateway
            implements Payable {

        private final String merchantId;

        public AbstractGateway(String merchantId) {
            this.merchantId = merchantId;
        }

        public String getMerchantId() {
            return merchantId;
        }

        public abstract double calculateFee(double amount);
    }

    // TODO 8.1: Implement CreditCardGateway
    public static class CreditCardGateway
            extends AbstractGateway {

        private String receipt =
                "No payment has been processed.";

        public CreditCardGateway(String merchantId) {
            super(merchantId);
        }

        // TODO 8.2: Calculate 2.5% fee
        @Override
        public double calculateFee(double amount) {
            return amount * 0.025;
        }

        // TODO 8.3: Process payment
        @Override
        public boolean processPayment(double amount) {

            if (!Double.isFinite(amount) || amount <= 0) {
                receipt = "Payment declined: invalid amount.";
                return false;
            }

            logTrace(amount);

            double fee = calculateFee(amount);
            double total = amount + fee;

            receipt = "PAYMENT SUCCESSFUL\n"
                    + "Merchant ID: " + getMerchantId() + "\n"
                    + "Payment Amount: $" + amount + "\n"
                    + "Processing Fee: $" + fee + "\n"
                    + "Total Amount: $" + total;

            return true;
        }

        @Override
        public String getReceipt() {
            return receipt;
        }
    }

    public static void main(String[] args) {

        System.out.println(
                "Day 08 Interfaces & Abstract Classes Challenge");
    }
}
