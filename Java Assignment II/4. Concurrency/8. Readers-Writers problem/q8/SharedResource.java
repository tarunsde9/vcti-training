package q8;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedResource {
    private int data = 0;

    private ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    public void read() {
        lock.readLock().lock();

        try {
            System.out.println(Thread.currentThread().getName() + " reading: " + data);
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.readLock().unlock();
        }
    }

    public void write(int value) {
        lock.writeLock().lock();

        try {
            data = value;
            System.out.println(Thread.currentThread().getName() + " writing: " + data);
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }
}
