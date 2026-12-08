import java.util.ArrayList;

public class RemoveDuplicate {
    public static void solve(ArrayList<Integer> arr) {
        if (arr == null || arr.size() < 2) {
            return;
        }

        int index = 1;
        for(int i=1; i<arr.size(); i++) {
            if(arr.get(i) != arr.get(index-1)) {
                arr.set(index, arr.get(i));
                index++;
            }
        }

        while(arr.size() > index)
            arr.remove(arr.size()-1);
    }
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(4);
        arr.add(4);
        arr.add(5);
        arr.add(7);
        arr.add(9);
        arr.add(9);
        arr.add(9);
        System.out.println(arr.toString());

        RemoveDuplicate.solve(arr);
        System.out.println(arr.toString());
    }
}
