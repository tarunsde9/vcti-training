class T1 extends Thread {
    @Override
    public void run() {
        for(int i=1; i<=10; i++) {
            if(i%2==0)
                System.out.print(i + " ");
        }
        System.out.println();
    }
}
