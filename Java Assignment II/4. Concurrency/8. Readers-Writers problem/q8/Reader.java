package q8;

import java.util.concurrent.locks.ReentrantReadWriteLock;

class Reader implements Runnable {

    private SharedResource resource;

    public Reader(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        resource.read();
    }
}
