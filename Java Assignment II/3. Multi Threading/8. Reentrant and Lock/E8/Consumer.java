package E8;

import java.util.*;
import java.util.concurrent.locks.*;

class Consumer implements Runnable {
    private Buffer buffer;

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        for(int i=0; i<5; i++) {
            buffer.consume();
        }
    }
}
