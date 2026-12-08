package E6;

import java.util.concurrent.LinkedBlockingQueue;

public class Main {
    public static void main(String[] args) {
        LinkedBlockingQueue<Integer> queue = new LinkedBlockingQueue<>();

        new ProducerQueue(queue);
        new ConsumerQueue(queue);
    }
}
