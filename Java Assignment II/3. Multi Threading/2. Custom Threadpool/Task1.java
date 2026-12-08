import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

class Task1 implements Runnable {
    @Override
    public void run() {
        for(int i=1; i<=5; i++) {
            System.out.println(i + " ");
        }
    }
}
