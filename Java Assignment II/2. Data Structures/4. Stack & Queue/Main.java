import java.util.ArrayList;
import java.util.ArrayList;

class Main {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.push(4);
        q.push(2);
        q.push(99);
        q.push(838);
        q.push(77);

        q.printQ();

        System.out.println(q.pop());
        System.out.println(q.pop());
        System.out.println(q.pop());

        q.printQ();
    }
}
