package q3;

import java.util.concurrent.*;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {8, 3, 6, 2, 7, 1, 5, 4};

        ForkJoinPool pool = new ForkJoinPool();

        pool.invoke(new MergeSortTask(arr, 0, arr.length - 1));

        pool.shutdown();

        System.out.println("Sorted Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
