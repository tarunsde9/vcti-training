package E8;

import java.util.*;
import java.util.concurrent.locks.*;

public class Buffer {
    private Queue<Integer> queue = new LinkedList<>();
    private int capacity = 3;

    private ReentrantLock lock = new ReentrantLock();

    private Condition notFull = lock.newCondition();
    private Condition notEmpty = lock.newCondition();

    public void produce(int value) {
        lock.lock();
        try {
            while(queue.size() == capacity) {
                notFull.await();
            }
            queue.add(value);
            System.out.println(
                    Thread.currentThread().getName() +
                            " produced : " + value
            );
            notEmpty.signal();
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public int consume() {
        lock.lock();
        try {
            while(queue.isEmpty()) {
                notEmpty.await();
            }
            int value = queue.poll();
            System.out.println(
                    Thread.currentThread().getName() +
                            " consumed: " + value
            );
            notFull.signal();
            return value;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return -1;
        } finally {
            lock.unlock();
        }
    }
}
