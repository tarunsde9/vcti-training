import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

class MyThreadPool {
    private BlockingDeque<Runnable> bq = new LinkedBlockingDeque<>();

    public MyThreadPool(int threads) {
        for(int i=0; i<threads; i++) {
            Thread worker = new Thread(() -> {
                while(true) {
                    try {
                        Runnable task = bq.take();
                        task.run();
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            });
            worker.start();
        }
    }

    public void submit(Runnable task) {
        bq.add(task);
    }
}
