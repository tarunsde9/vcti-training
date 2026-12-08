package E8;

import java.util.*;
import java.util.concurrent.locks.*;

class Producer implements Runnable {
    private Buffer buffer;
    private int start;

    public Producer(Buffer buffer, int start) {
        this.buffer = buffer;
        this.start = start;
    }

    @Override
    public void run() {
        for(int i=start; i<start+5; i++) {
            buffer.produce(i);
        }
    }
}
