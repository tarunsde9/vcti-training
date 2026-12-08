import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

class Task2 implements Runnable {
    @Override
    public void run() {
        for(int i=6; i<=10; i++) {
            System.out.println(i + " ");
        }
    }
}
