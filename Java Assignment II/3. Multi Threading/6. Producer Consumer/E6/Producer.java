package E6;

class Producer implements Runnable {
    A a;

    public Producer(A a) {
        this.a = a;
        Thread t = new Thread(this, "producer");
        t.start();
    }

    public void run() {
        int i=0;
        while(true) {
            a.set(i++);
            try { Thread.sleep(500); } catch (Exception e) {};
        }
    }
}
