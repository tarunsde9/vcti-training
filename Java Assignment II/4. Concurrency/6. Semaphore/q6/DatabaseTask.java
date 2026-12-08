package q6;

import java.util.concurrent.Semaphore;

class DatabaseTask implements Runnable {
    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " waiting for connection");

            Main.semaphore.acquire();

            Thread.sleep(2000);

            System.out.println(Thread.currentThread().getName() + " finished database operation");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if(!Thread.currentThread().isInterrupted()) {
                Main.semaphore.release();
            }
        }
    }
}
