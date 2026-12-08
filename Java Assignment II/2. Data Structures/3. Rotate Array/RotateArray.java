public class RotateArray {
    void rotate(int[] array, int k) {
        int n = array.length;
        if(n == 0) {
            System.out.println("This array contains no element.");
            return;
        }

        k %= n;
        reverse(array, 0, n-1);
        reverse(array, 0, k-1);
        reverse(array, k, n-1);

        return;
    }

    void reverse(int[] array, int start, int end) {
        while(start <= end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start++;
            end--;
        }
    }
}
