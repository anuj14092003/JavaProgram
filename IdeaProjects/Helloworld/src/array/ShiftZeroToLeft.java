package array;

import java.util.Arrays;

public class ShiftZeroToLeft {
    public static void main(String[] args) {
        int[] a={9,0,1,0,4,0};
        int[] b = new int[a.length];
//        int count = a.length-1;
//        for (int i=a.length-1;i>=0;i--){
//            if (a[i]!=0){
//                b[count--]= a[i];
//            }
//        }
        int count =0;
        for (int i=0;i<a.length;i++){
            if (a[i]!=0) b[count++]= a[i];
        }
        System.out.println(Arrays.toString(b));

    }
}
