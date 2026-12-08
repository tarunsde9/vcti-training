import java.util.ArrayList;
import java.util.ArrayList;

public class Queue {
    private ArrayList<Integer> queue;

    public Queue() {
        queue = new ArrayList<>();
    }

    void push(int val) {
        queue.add(val);
    }

    int pop() {
        if(queue.isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return queue.remove(0);
    }

    void printQ() {
        for(int i=0; i<queue.size(); i++) {
            System.out.print(queue.get(i) + " ");
        }
        System.out.println();
        return;
    }
}
