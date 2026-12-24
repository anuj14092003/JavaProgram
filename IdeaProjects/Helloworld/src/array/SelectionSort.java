package array;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] a = {8, 6, 7, 2, 5, 1, 4, 0, 3};
        sort(a);
        System.out.println(Arrays.toString(a));

    }

    public static void sort(int[] a) {
        for (int i = 0; i < a.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[minIndex]) minIndex = j;
            }
            int temp = a[i];
            a[i] = a[minIndex];
            a[minIndex] = temp;


        }
    }
}