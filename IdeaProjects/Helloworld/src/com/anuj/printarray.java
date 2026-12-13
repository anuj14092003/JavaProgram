package com.anuj;

import java.util.Scanner;

public class printarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int[] arr = new int[5];
//        arr[0] = 2;
//        arr[1] = 56;
//        arr[2] = 34;
//        arr[3] = 21;
//        arr[4] = 29;
//        System.out.println(arr[3]);


// input using lopos
        for (int i = 0; i < arr.length; i++) {
            arr[i] = in.nextInt();
        }
    }
}
