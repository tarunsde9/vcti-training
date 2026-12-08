public class LinkedList {
    Node head;
    Node last;
    LinkedList() { }

    void add(int val) {
        if(head == null) {
            head = new Node(val);
            last = head;
        } else {
            last.next = new Node(val);
            last = last.next;
        }
    }

    void remove(int val) {
        if(head == null) {
            System.out.println("The LinkedList is empty.");
            return;
        }

        if(head.val == val) {
            head = head.next;
            if(head == null) {
                last = null;
            }
            return;
        }

        Node temp = head;
        Node prev = null;
        while(temp != null) {
            if(temp.val == val) {
                prev.next = temp.next;
                if(temp == last) {
                    last = prev;
                }
                return;
            }
            prev = temp;
            temp = temp.next;
        }
        System.out.println("Element is not found in the LinkedList.");
    }

    void printValues() {
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}
