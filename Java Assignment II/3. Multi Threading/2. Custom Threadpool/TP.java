import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

class TP {
    public static void main(String[] args) {
        Task1 t1 = new Task1();
        Task2 t2 = new Task2();
        Task3 t3 = new Task3();

        MyThreadPool tp = new MyThreadPool(2);
        tp.submit(t1);
        tp.submit(t2);
        tp.submit(t3);
    }
}
