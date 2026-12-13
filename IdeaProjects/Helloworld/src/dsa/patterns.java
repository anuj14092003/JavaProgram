package dsa;


import java.util.Scanner;

public class patterns {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n  = sc.nextInt();

// 2nd method for inverted right angle triangle

//        for (int  i=1; i<=n;i++){
//            for (int j =n;j>=i;j--){
//                System.out.print("*");
//            }
//            System.out.println(" ");
//        }

//        inverted right angle traingle

//        for (int i = 1; i<=n;i++){
//            for (int j = 1; j<=n-i+1;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        solid pyramid

//        for (int i = 1; i<=n;i++){
//          spaces

//            for (int j= 1; j<=n-i;j++){
//                System.out.print(" ");
//            }
//            stars

//            for (int j = 1; j<=(2*i-1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        inverted pyramid

//        for (int i = 1; i<=n;i++){
////            spaces
//            for (int j= 1; j<=i-1;j++){
//                System.out.print(" ");
//            }
////            stars
//            for (int j = 1; j<=(2*n-2*i+1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//        hollow pattern

//        for (int i = 1; i<=n;i++){
//            for (int j =1; j<=6;j++){
//                if (i==1 || i==n){
//                    System.out.print("*");
//                }
//                else{
//                    if(j==1||j==6){
//                        System.out.print("*");
//
//                    }
//                    else {
//                        System.out.print(" ");
//                    }
//                }
//            }
//            System.out.println();
//        }

//        hollow right angle traingle

//        for (int  i = 1 ; i<=n; i++){
//            for ( int j=1; j<=i; j++ ){
//                if (i==n|| i == j || j ==1){
//                    System.out.print("*");
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println();
//        }

//        hollow pyramid pattern

//        for (int  i =1; i<=n;i++){
////            part 1
//            for (int j = 1; j<=n-i;j++){
//                System.out.print(" ");
//            }
////            part 2
//            if(i==1||i==n){
//               for (int  j = 1; j<= (2*i-1);j++){
//                   System.out.print("*");
//               }
//            }
//            else {
//                System.out.print("*");
//                for(int  j= 1; j<=(2*i-3);j++){
//                    System.out.print(" ");
//                }
//                System.out.print("*");
//            }
//            System.out.println();
//
//        }


//        solid dymond pattern

//        for (int  i = 1;i<=n;i++){
//            for (int j = 1;j<=(n-i);j++){
//                System.out.print(" ");
//            }
//            for (int  j=1; j<=(2*i-1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//
//        for (int i = 1; i<=n;i++){
//            if (i==1){
//                continue;
//            }
//            for (int  j = 1; j<=(i-1);j++){
//                System.out.print(" ");
//            }
//            for (int  j = 1; j<=(2*n-2*i+1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }


//        hollow diamond pattern

//        for (int  i =1;i<=n;i++) {
//
//            for (int j = 1; j<=n-i; j++) {
//                System.out.print(" ");
//            }
//            if (i == 1 ) {
//                for (int j = 1; j<= (2*i-1); j++) {
//                    System.out.print("*");
//                }
//            }
//            else {
//                System.out.print("*");
//                for (int j = 1; j <= (2*i-3); j++) {
//                    System.out.print(" ");
//                }
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int i =1;i<=n-1;i++){
//            for (int j = 1; j <=i ; j++) {
//                System.out.print(" ");
//            }
//            if (i==(n-1)){
//                System.out.print("*");
//            }
//            else {
//                System.out.print("*");
//                for (int j=1;j<=(2*(n-i)-3); j++)
//                {
//                    System.out.print(" ");
//
//                }
//                System.out.println("*");
//            }
//
//            }

////        butterfly pattern

//        for (int i=1;i<=n;i++){
//            for (int j=1;j<=i;j++){
//                System.out.print("*");
//            }
//             for (int j = 1; j <=(2*(n-i)) ; j++) {
//                System.out.print(" ");
//             }
//             for (int  j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//            System.out.println();
//        }
//        for (int i=1;i<=n;i++){
//            if (i==1){
//                continue;
//            }
//            for (int j =1;j<=(n-i+1);j++){
//                System.out.print("*");
//            }
//            for (int j=1;j<=(2*(i+1)-n);j++){
//                System.out.print(" ");
//            }
//            for (int j =1;j<=(n-i+1);j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//
//      right angle increasing alphbet program
//        for (int i=1;i<=n;i++){
//            for (int j=1;j<=i;j++){
//                char finalAns=(char)( j+'A'-1);
//                System.out.print(finalAns + " ");
//            }
//            System.out.println();
//        }
        

//        for (int i=1;i<=n;i++){
//            for (int j=1;j<=i;j++){
//                char finalAns= (char)('a'+n-j);
//                System.out.print(finalAns +" ");
//            }
//            System.out.println();
//        }








    }


}
