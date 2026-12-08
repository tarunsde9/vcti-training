package E8;

import java.util.*;
import java.util.concurrent.locks.*;

class Main {
    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Thread p1 = new Thread(new Producer(buffer, 1), "Producer-1");
        Thread p2 = new Thread(new Producer(buffer, 6), "Producer-2");

        Thread c1 = new Thread(new Consumer(buffer), "Consumer-1");
        Thread c2 = new Thread(new Consumer(buffer), "Consumer-2");

        p1.start();
        p2.start();

        c1.start();
        c2.start();

        try {
            p1.join();
            p2.join();
            c1.join();
            c2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
