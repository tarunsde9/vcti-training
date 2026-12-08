import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

class Task3 implements Runnable {
    @Override
    public void run() {
        for(int i=11; i<=15; i++) {
            System.out.println(i + " ");
        }
    }
}
