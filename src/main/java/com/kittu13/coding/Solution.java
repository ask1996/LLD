package com.kittu13.coding;

import java.util.HashMap;
import java.util.List;
import java.util.PriorityQueue;

public class Solution {

    static final int MOD = 1_000_000_007;

    // Recursive function to count good numbers
    public static int countGoodNumbers(int index, int n) {
        // Base case
        if (index == n) {
            return 1;
        }
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.keySet();

        int result = 0;
        // Even index
        if (index % 2 == 0) {
            int[] evenDigits = {0, 2, 4, 6, 8};
            for (int digit : evenDigits) {
                result = (result + countGoodNumbers(index + 1, n)) % MOD;
            }
        }
        // Odd index
        else {
            int[] primeDigits = {2, 3, 5, 7};
            for (int digit : primeDigits) {
                result = (result + countGoodNumbers(index + 1, n)) % MOD;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int n = 4;
        System.out.println(countGoodNumbers(0, n));
    }
}

