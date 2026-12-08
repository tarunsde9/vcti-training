public class BinarySearch {
    public int search(int[] array, int target) {
        int low = 0;
        int high = array.length-1;

        while(low <= high) {
            int mid = low+(high-low)/2;

            if(array[mid] == target) {
                return mid;
            }
            if(target < array[mid]) {
                high = mid-1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }
}
