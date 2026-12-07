package Strategy;

public class Processor {
    private  PaymentStrategy strategy;

    void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    void processPayment(int amount) {
        strategy.process(amount);
    }
}
