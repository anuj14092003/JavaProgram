package com.anuj;

public class EvenDigits {
    public static void main(String[] args) {
        int[] nums={12,-2,44,-11,21};
        System.out.println(findnumbers(nums));

    }
    static int findnumbers(int[] nums){
        int count=0;
        for (int num: nums){
            if (even(num)){
                count++;
            }
        }
        return count;

    }

    static boolean even(int num) {
int numberofdigits =digits(num);
if(numberofdigits % 2==0){
    return true;
}
 return false;
    }
    static int digits( int num){
        if (num<0){
            num=num*-1;
        }
        if (num==0){
            return 1;
        }

        int count=0;
        while(num>0){
            count++;
            num=num/10;
        }
        return count;
    }

}
