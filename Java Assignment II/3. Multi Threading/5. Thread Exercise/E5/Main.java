package E5;

public class Main {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();

        try {
            t1.start();
            t1.join();
            t2.start();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
