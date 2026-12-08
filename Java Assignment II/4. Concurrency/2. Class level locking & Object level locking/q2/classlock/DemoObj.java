package q2.classlock;

class DemoObj {
    public synchronized static void func() {
        System.out.println(Thread.currentThread().getName());
    }
}
