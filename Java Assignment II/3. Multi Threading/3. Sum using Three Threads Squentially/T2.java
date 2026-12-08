class T2 extends Thread {
    @Override
    public void run() {
        for(int i=1; i<=10; i++) {
            if(i%2==1)
                System.out.print(i + " ");
        }
        System.out.println();
    }
}
