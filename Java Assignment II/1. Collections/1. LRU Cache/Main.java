public class Main {
    public static void main(String[] args) {
        LRU lru = new LRU(3);
        lru.put(1, 'A');
        lru.put(2, 'B');
        lru.put(3, 'C');

        System.out.println(lru.get(1));
        lru.put(4, 'D');
        System.out.println(lru.toString());

        lru.put(5,'F');
        lru.put(6, 'K');
        System.out.println(lru.toString());
    }
}
