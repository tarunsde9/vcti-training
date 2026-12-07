package Strategy;

public class BitcoinPayment implements PaymentStrategy {
    @Override
    public void process(int amount) {
        System.out.println("The payment of amount " + amount + "rs is processed by Bitcoin." );
    }
}
