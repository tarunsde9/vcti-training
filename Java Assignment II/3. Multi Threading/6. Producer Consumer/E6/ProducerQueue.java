package E6;

import java.util.concurrent.LinkedBlockingQueue;

class ProducerQueue implements Runnable {
    LinkedBlockingQueue<Integer> queue;
    public ProducerQueue(LinkedBlockingQueue<Integer> queue) {
        this.queue = queue;
        Thread t = new Thread(this, "producer");
        t.start();
    }

    public void run() {
        int i=0;
        while (true) {
            try {
                queue.put(i);
                System.out.println("Set: " + i);
                i++;
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
