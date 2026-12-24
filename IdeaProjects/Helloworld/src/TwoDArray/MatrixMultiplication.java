package TwoDArray;

public class MatrixMultiplication {
    public static void main(String[] args) {
        int[][] a={{1,2,3},{1,1,2},{3,2,2}};
        int[][] b={{1,4,2},{2,1,1},{3,3,2}};
        int[][] c= new int[a.length][a.length];
        for (int i=0;i<a.length;i++){
            for (int j=0;j<a[i].length;j++){
                for (int k=0;k<a[i].length;k++){
                    c[i][j]+=a[i][k]*b[k][j];
                }
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
