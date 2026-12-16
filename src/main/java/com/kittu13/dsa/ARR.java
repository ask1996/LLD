package com.kittu13.dsa;

import java.util.HashSet;

public class ARR {
    public static int maxWater(int[] arr) {
        int n=arr.length;
        int left=0;
        int right=n-1;
        int leftMax=0;
        int rightMax=0;
        int result=0;
        while(left<right){
            if(arr[left]<arr[right]){
                if(arr[left]>leftMax){
                    leftMax=arr[left];
                }
                else{
                    result+=leftMax-arr[left];
                }
                left++;
            }
            else{
                if(arr[right]>rightMax){
                    rightMax=arr[right];
                }
                else{
                    result+=rightMax-arr[right];
                }
                right--;
            }
        }
        return result;
    }
    public static boolean findTriplets(int[] arr) {
        for(int i=0;i< arr.length -2;i++){
            HashSet<Integer> hs = new HashSet<>();
            for(int j=i+1;j< arr.length;j++){
                int num = -(arr[i] + arr[j]);
                if(hs.contains(num)){
                    return true;
                }
                hs.add(arr[j]);
            }
        }
        return false;
    }
    int countWays(int n) {
        int prev1 = 1;
        int prev2 = 1;
        int curr = n;
        for(int i=2; i<=n; i++){
            curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return curr;
    }
//    public static void main(String[] args) {
//        int[] arr = {5, 32, 1, 7, 10, 50, 19, 21, 2};
//        System.out.println(findTriplet(arr) ? "true" : "false");
//    }
//    public static boolean findTriplet(int[] arr) {
//
//    }
}
