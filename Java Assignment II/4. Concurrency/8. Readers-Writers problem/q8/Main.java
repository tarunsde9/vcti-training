package q8;

public class Main {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread r1 = new Thread(new Reader(resource), "Reader-1");
        Thread r2 = new Thread(new Reader(resource), "Reader-2");
        Thread r3 = new Thread(new Reader(resource), "Reader-3");

        Thread w1 = new Thread(new Writer(resource, 100), "Writer-1");
        Thread w2 = new Thread(new Writer(resource, 200), "Writer-2");

        r1.start();
        r2.start();
        r3.start();

        w1.start();
        w2.start();
    }
}
