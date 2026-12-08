class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1,4,5,6,7,10,11,42,55,95,124};

        System.out.println("Array before rotation: ");
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        RotateArray r = new RotateArray();
        r.rotate(arr, 5);

        System.out.println();
        System.out.println("Array after rotation: ");
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
