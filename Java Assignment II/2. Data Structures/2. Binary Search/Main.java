class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1,4,5,6,7,10,11,42,55,95,124};
        BinarySearch bs = new BinarySearch();

        int index = bs.search(arr, 55);
        System.out.println(index);

    }
}
