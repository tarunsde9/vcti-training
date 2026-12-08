package Q1.objectsync;

class Task implements Runnable {
    Incrementer obj;

    Task(Incrementer obj) {
        this.obj = obj;
    }

    @Override
    public void run() {
        for (int i=0; i<5; i++) {
            obj.increment();
        }
    }
}
