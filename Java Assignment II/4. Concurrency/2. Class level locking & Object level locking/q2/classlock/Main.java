package q2.classlock;

public class Main {
    public static void main(String[] args) {

        DemoObj demoObj = new DemoObj();
        DemoObj demoObj1 = new DemoObj();

        Thread t1 = new Thread(() -> demoObj.func(), "Thread-1");
        Thread t2 = new Thread(() -> demoObj1.func(), "Thread-2");

        t1.start();
        t2.start();
    }
}
