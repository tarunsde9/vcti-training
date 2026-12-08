package q6;

import java.util.concurrent.Semaphore;

public class Main {
    static Semaphore semaphore = new Semaphore(3);
    public static void main(String[] args) {
        for(int i=1; i<=10; i++) {
            Thread t = new Thread(new DatabaseTask(), "Thread-"+i);
            t.start();
        }
    }
}
