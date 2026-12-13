package com.anuj;

public class Max {
    public static void main(String[] args) {
        int[] arr={1,3,2,9,7};
        System.out.println(maxRange(arr,1,3));

    }
//    static int maxRange(int[] arr){
//
//if (arr.length==0){
//    return -1;
//
//    }
//int maxVal=arr[0];
//for(int i=1;i< arr.length;i++){
//    if(arr[i]>maxVal){
//        maxVal=arr[i];
//    }
//}return maxVal;
//}}
//in range

static int maxRange(int[] arr,int start, int end){

    int maxVal=arr[start];
    for(int i=start;i<=end;i++){
        if(arr[i]>maxVal){
            maxVal=arr[i];
        }
    }return maxVal;
}}