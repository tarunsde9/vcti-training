package CountCalls;

public class Thread1 extends Thread {
    @Override
    public void run() {
        for(int i=1; i<=2; i++) {
            CountCalls.callFunction();
        }
    }
}
