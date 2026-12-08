package E6;

import java.util.concurrent.LinkedBlockingQueue;

class ConsumerQueue implements Runnable {
    LinkedBlockingQueue<Integer> queue;

    public ConsumerQueue(LinkedBlockingQueue<Integer> queue) {
        this.queue = queue;
        Thread t = new Thread(this, "consumer");
        t.start();
    }

    public void run() {
        while (true) {
            try {
                int value = queue.take();
                System.out.println("Get: " + value);
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
