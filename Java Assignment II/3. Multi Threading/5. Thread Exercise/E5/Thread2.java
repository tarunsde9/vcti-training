package E5;

public class Thread2 extends Thread {
    @Override
    public void run() {
        for(int i=6; i<=10; i++) {
            System.out.println(i);
        }
    }
}
