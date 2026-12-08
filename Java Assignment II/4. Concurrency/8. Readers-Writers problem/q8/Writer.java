package q8;

import java.util.concurrent.locks.ReentrantReadWriteLock;

class Writer implements Runnable {

    private SharedResource resource;
    private int value;

    public Writer(SharedResource resource, int value) {
        this.resource = resource;
        this.value = value;
    }

    public void run() {
        resource.write(value);
    }
}
