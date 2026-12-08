package E6;

class Consumer implements Runnable {
    A a;

    public Consumer(A a) {
        this.a = a;
        Thread t = new Thread(this, "consumer");
        t.start();
    }

    public void run() {
        while(true) {
            a.get();
            try { Thread.sleep(2000); } catch (Exception e) {};
        }
    }
}
