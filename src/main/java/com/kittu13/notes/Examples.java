package com.kittu13.notes;

import java.util.*;

public class Examples {


    public static void main(String[] args) {
//        dep("adsczx", new int[]{1, 2, 3});
//        dep("adsczx", 1, 2, 3);
//        dep("adsczx", List.of(1,2,3));
//        System.out.println("output: " );
//        System.out.println( 1^1^2);
//        int[] res = {1,2,3,4,5};
//        char[][] board = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
//        System.out.println(convert("PAYPALISHIRING", 3));
//        HashMap<String, Integer> hm = new HashMap<>();
//        Iterator<Map.Entry<String,Integer>> et = hm.entrySet().iterator();
          System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6)));
    }
    public static int[] searchRange(int[] nums, int target) {
        int l = nums.length - 1;
        int s = 0;
        int f = -1;
        while(s<l){
            int m = s + (l-s +1)/2;
            if(target == nums[m]){
                f = m;
                break;
            }
            if(nums[m] < nums[l] && target > nums[l]){
                l = m;
            } else {
                s = m;
            }
        }
        if(f==-1){
            return new int[]{-1,-1};
        }
        int a1 = f;
        int a2 = f;
        while(a1>=0){
            if(nums[a1] == nums[f]){
                a1--;
            } else{
                break;
            }
        }
        while(a2<nums.length){
            if(nums[a2] == nums[f]){
                a2++;
            } else{
                break;
            }
        }
        return new int[]{a1+1,a2-1};
    }
    public static String convert(String s, int numRows) {
        int n = s.length();
        boolean check = true;

        int l = numRows + numRows/2;
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            int temp = 0;
            int k = l - 2*i>0?l - 2*i:l;
            while(i + temp<=n-1){
                res.append(s.charAt(i + temp));
                temp = temp + k;
            }
        }
        return res.toString();
    }
    public static boolean backspaceCompare(String s, String t) {
        int i = s.length()-1;
        int j = t.length()-1;
        while(i>=0 && j>=0){
            if(s.charAt(i) !=  '#' && t.charAt(j) != '#' && s.charAt(i) != t.charAt(j)){
                return false;
            } else if(s.charAt(i) == t.charAt(j)){
                i--;
                j--;
            } else{
                i = i-2;
                j = j-2;
            }

        }
        return i == -1 && j == -1;
    }
// var args
    public static void dep(String name, int... num){
        int[] nu = num;
        outerloop:
        for(int n: num){
            for (int i = 0; i <3 ; i++) {
                System.out.println(name + n);
                break outerloop;
            }

        }
    }
    public static int characterReplacement(String s, int k) {
        int i = 0;
        int j = 0;
        int max = 0;
        int res = 0;
        int[] mp = new int[26];
        for(j=0;j<s.length();j++){
            mp[s.charAt(j) - 'A']++;
            max = Math.max(max, mp[s.charAt(j) - 'A']);
            while(j - i + 1 - max > k){
                mp[s.charAt(i) - 'A']--;
                i++;
            }
            res = Math.max(res, j - i + 1);
        }
        return res;
    }
    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prod = new int[n];
        prod[0] = 1;
        for(int i = 1; i < n; i++) {
            prod[i] = prod[i-1]*nums[i];
        }
        int temp = 1;
        for(int j = n-2;j>=0;j--){
            temp = nums[n-1]*temp;
            prod[j] = temp*prod[j];
        }
        return prod;
    }
    public static List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> res = new ArrayList<>();
        int n = nums.length;
        for (int i = 1; i < n+1; i++) {
            int temp = Math.abs(nums[i-1]);
            if(nums[temp -1] < 0){
                res.add(temp);
            }
            nums[temp - 1]  = nums[temp - 1]*-1;
        }
        return res;
    }

    public static int findUnsortedSubarray(int[] nums) {
        int i = Integer.MIN_VALUE;
        int max = Integer.MIN_VALUE;
        int rp = 0;
        for (int j = 0; j < nums.length; j++) {
            if(nums[j] <  max){
                int temp = i >= 0 ? i - 1: j -1;
                rp = j;
                while(temp >= 0 && nums[j] < nums[temp]){
                    temp--;
                }
                i = temp + 1;
            }
            max = Math.max(max, nums[j]);
        }
        return rp>0 ? rp - i + 1:0;
    }
    public static boolean circularArrayLoop(int[] nums) {
        var notCycles = new HashSet<Integer>();
        var n = nums.length;
        for(int i = 0; i < nums.length; i++) {
            var direction = Math.signum(nums[i]);
            var slow = i;
            var fast = i;
            do {
                slow = getCurrIndex(fast, nums, direction);
                fast = getCurrIndex(fast, nums, direction);
                if(fast!=-1){
                    fast = getCurrIndex(fast, nums, direction);
                } else {
                    notCycles.add(fast);
                }

            } while (fast!=slow && fast!=-1 && slow!=-1);
            if (slow != -1 && slow == fast)
                return true;
        }
        return false;
    }
    public static int getCurrIndex(int i, int[] nums, float direction){
        float current  = Math.signum(nums[i]);
        if(current*direction == -1){
            return -1;
        }
        int l = (i+nums[i])%(nums.length - 1);
        return l;
    }

    public static int numMatchingSubseq(String s, String[] words) {
        Map<String,Integer> map = new HashMap<>();
        for(String str:words){
            map.put(str,map.getOrDefault(str,0)+1);
        }
        int res = 0;
        for (String word : map.keySet()) {
            if (checkValid(s, word)) {
                res = res + map.get(word);
            }
        }
        return res;
    }

    public static boolean checkValid(String s, String word){
        int i = -1;
        for (int j = 0; j < word.length(); j++) {
            do {
                i++;
            } while (i < s.length() && word.charAt(j) != s.charAt(i));
            if(i>=s.length()){
                return false;
            }
        }
        return true;
    }

    public static boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];
        boolean result = false;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0)) {
                    result = backtrack(board, word, visited, i, j, 0);
                    if (result) return true;
                }
            }
        }

        return false;
    }

    private static boolean backtrack(char[][] board, String word, boolean[][] visited, int i, int j, int index) {
        if (index == word.length()) {
            return true;
        }

        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length || visited[i][j] || board[i][j] != word.charAt(index)) {
            return false;
        }

        visited[i][j] = true;

        if (backtrack(board, word, visited, i + 1, j, index + 1) ||
                backtrack(board, word, visited, i - 1, j, index + 1) ||
                backtrack(board, word, visited, i, j + 1, index + 1) ||
                backtrack(board, word, visited, i, j - 1, index + 1)) {
            return true;
        }

        visited[i][j] = false;
        return false;
    }
    public int lengthOfLongestSubstring(String s) {

        int n = s.length();
        int l[] = new int[256];
        Arrays.fill(l,-1);
        int i = 0;
        int res = 0;
        for (int j = 0; j < s.length(); j++) {
            if(s.charAt(j) > 0){
                i = Math.max(i,l[s.charAt(j)] + 1);
            }
            l[s.charAt(j)] = j;
            res = Math.max(res, j-i + 1);
        }
        return res;
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(0,list, new ArrayList<>(), candidates, target);
        return list;
    }


    public void backtrack(int start, List<List<Integer>> list, List<Integer> temp, int[] candidates, int remaining){
        if(remaining < 0){
            return;
        } else if(remaining == 0){
            list.add(new ArrayList<>(temp));
        }
        for (int i = start; i < candidates.length; i++) {
            temp.add(candidates[i]);
            backtrack(i,list,temp,candidates,remaining-candidates[i]);
            temp.remove(temp.size()-1);

        }
    }
//    public List<List<String>> partition(String s) {
//        List<List<Integer>> list = new ArrayList<>();
//        backtrack(s,new ArrayList<>(), list,0, "");
//    }

    public void backtrack(String s, List<String> temp, List<List<Integer>> list, int index, String t){
        if(!t.isBlank() && checkPalindrome(t)){
            temp.add(t);
        } else {
            return;
        }
        if(index == s.length()) {
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            backtrack(s,temp, list, index+1, t);
        }

    }

    public boolean checkPalindrome(String s){
        int i = 0;
        int j = s.length() -1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public static int totalFruit(int[] fruits) {
        int i = 0;
        int ans = 0;
        Map<Integer, Integer> mp = new HashMap<>();
        int freq = 0;
        for (int j = 0; j < fruits.length; j++) {
            if(freq == 2 && (mp.get(fruits[j])== null || mp.get(fruits[j]) == 0)){
                while (freq == 2){
                    mp.put(fruits[i], mp.get(fruits[i]) - 1);
                    if(mp.get(fruits[i]) == 0){
                        freq--;
                    }
                    i++;
                }
            }
            if((mp.get(fruits[j])== null || mp.get(fruits[j]) == 0)) freq++;
            mp.put(fruits[j], mp.getOrDefault(fruits[j],0) + 1);
            ans = Math.max(j-i+1, ans);
            }
        return ans;
        }

//    Input: target = 7, nums = [2,3,1,2,4,3] Output: 2
    public static int minSubArrayLen(int target, int[] nums) {
        int i = 0;
        int sum = 0;
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < nums.length; j++) {
            sum = sum + nums[j];
            if(sum == target){
                ans = Math.min(ans, j-i+1);
            }
            if(sum>target){
                do {
                    sum = sum - nums[i];
                    i++;
                    if(sum==target){
                        ans = Math.min(ans, j-i+1);
                    }
                } while (sum >= target);

            }


        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
    public int findMaxLength(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == 0){
                nums[i] = -1;
            }
        }
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0,-1);
        int ans =0;
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            if(hm.containsKey(sum)){
                ans = Math.max(i- hm.get(sum), ans);
            } else {
                hm.put(sum, i);
            }
        }
        return ans;
    }

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> hm = new HashMap<>();
        int sum =0;
        int count = 0;
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i-1] + nums[i];
        }
        hm.put(0,1);
        for (int i = 0; i < nums.length; i++) {
            sum = nums[i];
            if(hm.containsKey(sum - k)){
                count = count + hm.get(sum-k);
            }
            hm.put(sum, hm.getOrDefault(sum ,0) + 1);
        }
        return count;
    }
}
