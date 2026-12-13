package com.anuj;

public class Selection_1_ {
    public static void main(String[] args) {
        int[] arr={3,5,1,7,9,2};
        selectionSort(arr);
        System.out.println(arr);
    }
    // Method of Selection Sort
    static void selectionSort(int [] arr){
        for(int i=0; i<arr.length; i++){
            // Find the Maximum Index in the Remaining array and Swap with its correct index
            int last = arr.length - i - 1;
            int maxIndex = getMaxIndex(arr, 0, last);
            swap(arr, maxIndex, last);
        }
    }

    static void swap(int [] arr, int a , int b){
        int temp = arr[a];
        arr[a]   = arr[b];
        arr[b]   = temp;
    }

    static int getMaxIndex(int [] arr, int start, int end){
        int max = start;
        for(int i = start; i <= end; i++){
            if(arr[max] < arr[i])
                max = i;
        }
        return max;
    }
}

