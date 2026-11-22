public class ArrayMultidimensional {
    static void main(String[] args) {
        int[] arr1;
        int[][] arr01;
        int[] arr2 = new int[5];
        int[][] arr02 = new int[2][3];
        int[] arr3 = {1, 2, 3, 4, 5};
        int[][] arr03 = {{10, 20}, {20, 40}};
        int i = 0;
        while (i < arr3.length) {
            System.out.println(arr3[i]);
            i++;
        }
        int j = 0;
        while (j < arr03.length) {
            int k = 0; // Reset k for every row
            while (k < arr03[j].length) {
                System.out.println(arr03[j][k]);
                k++;

            }
            j++;

        }

    }
}
