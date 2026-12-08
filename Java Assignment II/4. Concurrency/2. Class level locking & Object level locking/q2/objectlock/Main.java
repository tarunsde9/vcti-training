package q2.objectlock;

public class Main {
    public static void main(String[] args) {
        DemoObj demoObj = new DemoObj();
        DemoObj demoObj1 = new DemoObj();
        Thread t1 = new Thread(() -> {
            try {
                demoObj.func();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Thread-1");
        Thread t2 = new Thread(() -> {
            try {
                demoObj1.func();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "Thread-2");

        t1.start();
        t2.start();
    }
}
