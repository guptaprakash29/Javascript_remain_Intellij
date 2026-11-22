public class Array {
    static void main(String[] args) {

        // 1. Declaration (without creating the array yet)
        int[] arr;
        String[] arr1;
/*        
        arr = new int[]{1, 2, 3};
        arr1 = new String[]{"Apple", "Mango"};

        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr1[0]);
        System.out.println(arr1[1]);

        int i = 0;
        while (i < arr1.length) {
            System.out.println(arr1[i]);
            i++;

        }
*/
        // 2. Declaration + Creation

        int[] arr2 = new int[5];
/*
        arr2[0] = 1;
        arr2[1] = 2;
        arr2[2] = 3;
        arr2[4] = 4;

        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = (i + 1) * 10;
            System.out.println(arr2[i]);
        }
*/
        // 3. Declaration + Initialization (direct values)
        int[] arr3;
        int[] arr4 = new int[5];
        int[] arr5 = {1, 2, 3, 4, 5};
        int j = 0;
        do {
            System.out.println(arr5[j]);
            j++;
        } while (j < arr5.length);

    }
}
