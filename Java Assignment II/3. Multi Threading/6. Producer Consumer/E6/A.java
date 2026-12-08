package E6;

class A {
    private int num;
    private boolean valueSet = false;

    public synchronized void set(int num) {
        while(valueSet) {
            try { wait(); } catch (Exception e) {};
        }
        System.out.println("Set: " + num);
        this.num = num;
        valueSet = true;
        notify();
    }

    public synchronized void get() {
        while(!valueSet) {
            try { wait(); } catch (Exception e) {};
        }
        System.out.println("Get: " + num);
        valueSet = false;
        notify();
    }
}
