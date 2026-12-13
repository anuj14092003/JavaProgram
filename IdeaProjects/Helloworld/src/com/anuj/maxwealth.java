package com.anuj;

public class maxwealth {
    public static void main(String[] args) {

    }
    public int maximumwealth(int[][] accounts) {
        int ans = Integer.MIN_VALUE;
        for (int p = 0; p < accounts.length; p++) {
            int sum = 0;
            for (int a = 0; a < accounts[p].length; a++) {
sum+=accounts[p][a];

            }
if (sum>ans){
    ans=sum;
}
        }
        return ans;
    }

}
