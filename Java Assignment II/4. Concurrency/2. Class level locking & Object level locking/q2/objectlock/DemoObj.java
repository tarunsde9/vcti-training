package q2.objectlock;

class DemoObj {
    public synchronized void func() throws InterruptedException {
        System.out.println(Thread.currentThread().getName());
        Thread.sleep(1000);
    }
}
