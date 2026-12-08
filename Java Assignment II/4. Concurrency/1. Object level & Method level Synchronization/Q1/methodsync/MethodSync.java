package Q1.methodsync;

public class MethodSync {
    static int i=0;

    public static void main(String args[]) {
        Thread t1 = new Thread(new Task(), "Thread-1");
        Thread t2 = new Thread(new Task(), "Thread-2");
        t1.start();
        t2.start();
    }

    synchronized public static void increment() {
        i++;
        System.out.println(Thread.currentThread().getName() + " : " + i);
    }
}
