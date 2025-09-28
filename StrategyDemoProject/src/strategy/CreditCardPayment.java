package strategy;

/**
 * Concrete strategy: credit card payment.
 */
public class CreditCardPayment implements PaymentStrategy {
    private final String cardNumber;

    public CreditCardPayment(String cardNumber) {
        if (cardNumber == null || cardNumber.trim().length() < 4) {
            throw new IllegalArgumentException("cardNumber must be at least 4 digits");
        }
        this.cardNumber = cardNumber.trim();
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.err.println("[CreditCardPayment] Invalid amount: " + amount);
            return;
        }
        String last4 = cardNumber.substring(cardNumber.length() - 4);
        System.out.printf("Paid $%.2f using Credit Card ending %s%n", amount, last4);
    }
}
