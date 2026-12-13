package RECURSION;

public class basiicss {
    public static int bs(int[] arr,int s,int e,int k) {
        if (s > e) {
            return -1;
        }
        int m = s + (e - s) / 2;
        if (arr[m] == k) {
            return m;
        }


       else if (arr[m] < k) {
            return bs(arr, m + 1, e,k);
        } else {
            return bs(arr, s, m - 1, k);
        }

    }
    public static void main(String[] args) {
        int[] arr= {1,3,6,7,9};
        System.out.println(bs(arr,0, arr.length-1,9));


    }


    }
