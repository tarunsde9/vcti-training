package Strategy;

public class Main {
    public static void main(String[] args) {
        Processor processor = new Processor();

        processor.setStrategy(new CreditCardPayment());
        processor.processPayment(500);

        processor.setStrategy(new PayPalPayment());
        processor.processPayment(1000);
    }
}
