package com.anuj;

import java.util.Arrays;

public class selection {
    public static void main(String[] args) {
        int[] arr={4,6,8,1,23,-23};
        select(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void select(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            } swap(arr,minIndex,i);

        }
    }
    static void swap(int[] arr, int a, int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

    }
}
