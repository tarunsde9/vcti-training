package Q1.methodsync;

class Task implements Runnable {
    @Override
    public void run() {
        for (int i=0; i<5; i++) {
            MethodSync.increment();
        }
    }
}
