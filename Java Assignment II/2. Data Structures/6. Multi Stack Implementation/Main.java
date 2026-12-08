class Main {
    public static void main(String[] args) {
        MultiStack ms = new MultiStack(3);

        ms.push(10);
        ms.push(20);
        ms.push(30);
        ms.push(40);
        ms.push(50);
        ms.push(60);
        ms.push(70);

        ms.display();

        System.out.println("Popped: " + ms.pop());
        System.out.println("Popped: " + ms.pop());

        ms.display();
    }
}
