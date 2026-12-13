package com.anuj;

import java.util.Arrays;

public class linearsearch_In_2D_array {
    public static void main(String[] args) {


        int[][] arr = {
                {1, 3, 5},
                {2, 4, 6},
                {3, 7, 9}
        };
        int target = 6;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int[][] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    return new int[]{i,j};

                }

            }
        }return new int[]{-1,-1};


    }
}


