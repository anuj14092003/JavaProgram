package TwoDArray;

import java.util.Arrays;

public class linearsearch {
    public static void main(String[] args) {
        int[][] a={{1,2},{3,4,5},{6,7,8,9},{10}};
        System.out.println(Arrays.toString(search(a,5)));

    }
    public static int[] search(int[][]a,int key){
        for (int i=0;i<a.length;i++){
            for (int j=0;j<a[i].length;j++){
                if (a[i][j]==key){
                    return new int[] {i,j};
                }
            }

        }
        return new int[] {-1,-1} ;
    }
}
