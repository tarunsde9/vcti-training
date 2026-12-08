package Q1.objectsync;

class Incrementer {
    int i = 0;

    public void increment() {
        synchronized(this) {
            i++;
            System.out.println(Thread.currentThread().getName() + " : " + i);
        }
    }
}
