import java.util.ArrayList;
import java.util.List;

public class Q1 {
    public static void main(String[] args) {
        List<int[]> list = new ArrayList<>();
        for(int i=0; i<100; i++) {
            list.add(new int[1000000]);
            if(i%5==0) list.clear();
        }
        System.out.println("Completed without OutOfMemoryError");
    }
}
