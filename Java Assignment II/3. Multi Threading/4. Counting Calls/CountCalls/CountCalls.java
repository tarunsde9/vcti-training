package CountCalls;

public class CountCalls {
    private static int count=0;
    synchronized public static void callFunction() {
        count++;
        System.out.println(Thread.currentThread().getName() + " - count: " + count);
    }

    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread1 t2 = new Thread1();
        Thread1 t3 = new Thread1();

        t1.start();
        t2.start();
        t3.start();
    }
}
