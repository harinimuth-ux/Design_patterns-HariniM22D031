package strategy;

/**
 * Demo runner for Strategy pattern.
 */
public class StrategyDemo {
    public static void main(String[] args) {
        PaymentContext ctx = new PaymentContext();

        // Use Credit Card strategy
        ctx.setPaymentStrategy(new CreditCardPayment("1234567890123456"));
        ctx.executePayment(100.00);

        // Switch to PayPal strategy at runtime
        ctx.setPaymentStrategy(new PayPalPayment("user@example.com"));
        ctx.executePayment(250.50);

        // Defensive examples
        ctx.executePayment(-5.0); // invalid amount handled by strategies
        try {
            ctx.setPaymentStrategy(null); // will throw IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.err.println("[StrategyDemo] Tried to set null strategy: " + e.getMessage());
        }
    }
}
