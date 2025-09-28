package strategy;

/**
 * Context that uses a PaymentStrategy.
 */
public class PaymentContext {
    private PaymentStrategy strategy;

    public PaymentContext() { }

    public PaymentContext(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setPaymentStrategy(PaymentStrategy strategy) {
        if (strategy == null) throw new IllegalArgumentException("strategy cannot be null");
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.err.println("[PaymentContext] No payment strategy selected.");
            return;
        }
        try {
            strategy.pay(amount);
        } catch (Exception e) {
            System.err.println("[PaymentContext] Payment failed: " + e.getMessage());
        }
    }
}
