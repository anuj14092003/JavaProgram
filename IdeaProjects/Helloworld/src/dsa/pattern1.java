package dsa;

public class pattern1 {
    public static void main(String[] args) {
        int n= 5;
 int count =1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
//                System.out.println("*\t");

//                System.out.println(i+ "\t");

//                System.out.println(j+ "\t");

                System.out.print(count+"\t");
                count++;
            }
            System.out.println();
        }
    }
}
