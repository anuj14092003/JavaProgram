package dsa;

public class pattern2 {
    public static void main(String[] args) {
        int n=5;

//        for(int i=1;i<=n;i++){
//            for(int j=1;j<=(n+1-i);j++){
//                System.out.print("*\t");
//            }
//            System.out.println();
//        }

        for(int i= 1;i<=n; i++){

            for(int j=1;j<=(n-i);j++){
                System.out.print("\t");
            }
            for(int j = 1; j<=i; j++){
                System.out.print("*\t");
            }
            System.out.println();
        }

    }
}
