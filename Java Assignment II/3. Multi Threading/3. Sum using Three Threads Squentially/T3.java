class T3 extends Thread {
    int o=0, e=0, t=0;
    @Override
    public void run() {
        for(int i=1; i<=10; i++) {
            if(i%2==0)  e+=i;
            else o+=i;
        }
        System.out.println("Sum of Odd numbers: " + o);
        System.out.println("Sum of Even numbers: " + e);
        System.out.println("Total sum: " + (o+e));
    }
}
