package strategy;

/**
 * Concrete strategy: PayPal payment.
 */
public class PayPalPayment implements PaymentStrategy {
    private final String email;

    public PayPalPayment(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid PayPal email");
        }
        this.email = email.trim();
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.err.println("[PayPalPayment] Invalid amount: " + amount);
            return;
        }
        System.out.printf("Paid $%.2f using PayPal account: %s%n", amount, email);
    }
}
