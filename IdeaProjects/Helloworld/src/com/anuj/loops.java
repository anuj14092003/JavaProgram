package com.anuj;

import java.util.Scanner;

public class loops {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        System.out.println("enter  starting range:");
        int a = s.nextInt();

        System.out.println("enter  ending range:");
        int b = s.nextInt();

//        palindrome in given range

//         int count = 0;
//         for (int i=a;i<=b;i++){
//             int j=i;
//             int rev=0;
//             int m=j;
//             while(j>0){
//                 int r = j%10;
//                 rev = rev*10+r;
//                 j/=10;
//             }
//             if (m==rev){
//                 count++;
//                 if(count%2!=0){
//                     System.out.println(m);
//                 }
//             }
//
//         }

//      second maximum  strong number in given range

//        int strongCount = 0;
//
//        for (int i = b; i >= a; i--) {
//            int n = i;
//            int sum = 0;
//            int m = n;
//            while (n > 0) {
//                int r = n % 10;
//                int fact = 1;
//                for (int j = 1; j <= r; j++) {
//                    fact *= j;
//                }
//                sum += fact;
//                n /= 10;
//            }
//
//            if (m == sum) {
//                strongCount++;
//                if (strongCount == 2) {
//                    System.out.println(m);
//                    break;
//
//                }
//            }
//        }

//       first smallest  armstrong number in given range

        int armsCount = 0;
        for (int i =a; i<=b; i++){
            int n = i;
            int sum= 0;
            int  m = n;
            int count = 0;

            while(n>0){
                n/=10;
                count++;

            }
            n=m;
            while(n>0){
                int r  = n%10;
                int pow = 1;
                for (int j=1; j<=count; j++) {
                    pow *= r;
                }
                    sum+=pow;
                    n/=10;

                }
                if(m==sum){
                    System.out.println(m);
                    break;



                }
            }
        }
    }



