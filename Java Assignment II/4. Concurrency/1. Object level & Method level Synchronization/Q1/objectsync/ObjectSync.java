package Q1.objectsync;

public class ObjectSync {
    public static void main(String args[]) {
        Incrementer obj = new Incrementer();

        Thread t1 = new Thread(new Task(obj), "Thread-1");
        Thread t2 = new Thread(new Task(obj), "Thread-2");
        t1.start();
        t2.start();
    }
}
