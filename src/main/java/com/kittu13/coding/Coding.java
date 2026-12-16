package com.kittu13.coding;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Coding {
    public static void main(String[] args) {
//        int[] arr = { 1, 4, 45, 6, 10, 8 };
//        int target = 13;
//        TreeMap<Integer, String> tm = new TreeMap<>();
//        tm.put(4, "asda");
//        tm.put(1, "asda");
//        tm.put(2, "asda");
//        tm.put(7, "asda");
//        tm.put(5, "asda");
//        Set<Map.Entry<Integer, String>> e =  tm.entrySet();
//        for(Integer i : tm.keySet()){
//            System.out.println(i);
//        }
//        String input = "hello";
//        Optional<Character> firstUnique = input.chars()
//                .mapToObj(c -> (char)c)
//                .collect(Collectors.groupingBy(
//                        Function.identity(),
//                        LinkedHashMap::new,
//                        Collectors.counting()
//                ))
//                .entrySet().stream()
//                .filter(e -> e.getValue() == 1)
//                .map(Map.Entry::getKey)
//                .findFirst();
//        List<Integer> persons = Arrays.asList(
//                1,2,3);
//        OptionalDouble averageAge = persons.stream().mapToInt(Integer:: intValue).average();
//        IntStream.of(0, 1, 2).boxed().sorted((i1,i2) -> i2-i1).mapToInt(Integer:: intValue).average();
//        List<String> strings = Arrays
//                .asList("apple", "banana", "cherry", "date", "grapefruit");
//        strings.stream().max((a,b)-> a.length() - b.length());
//
//        String inputString = "Java Concept Of The Day";
//        List<Character> ls =  inputString.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(
//                Function.identity(), Collectors.counting()
//        )).entrySet().stream().filter(e -> e.getValue() > 1).map(e -> e.getKey()).collect(Collectors.toList());
//        if (hasTripletSum(arr, target))
//            System.out.println("true");
//        else
//           System.out.println(longestString);
//        Map<Integer, Double> mp =  persons.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.averagingInt(x ->x)));
//        mp.forEach((k,v) -> System.out.println( v + " key and value " + k));
//        System.out.println();
//        longestUniqueSubstr("geeksforgeeks");
//        minSubArrayLen(7, new int[]{2,3,1,2,4,3});
        float s = 0.7f;
        System.out.println(s);
    }

    static boolean hasTripletSum(int[] arr, int target) {
        for(int i=0;i<arr.length - 2;i++){
            HashSet<Integer> hs = new HashSet<>();
            for (int j = i+1; j < arr.length; j++) {
                if(hs.contains(target - (arr[i] + arr[j]))){
                    return true;
                }
                hs.add(arr[j]);
            }
        }
        return false;
    }

    public static int longestUniqueSubstr(String s) {
        // code here
        int n = s.length();
        int[] b = new int[26];
        int i = 0;
        int j = 0;

        int res = 0;
        Arrays.fill(b,-1);
        while(i<n){
            if(b[s.charAt(i) - 'a'] < j){
                j = i;
                b[s.charAt(i) - 'a'] = 0;
            }
            int max = i - j + 1;
            res =  Math.max(max, res);
            b[s.charAt(i) - 'a']++;
            i++;
        }
        return res;
    }

    static int countTriplet(int[] arr) {
        int count = 0;
        for (int i = arr.length -1; i > 2 ; i--) {
            int left = 0;
            int right = i - 1;
            int target = arr[i];
            while (left < right){
                if(arr[left] + arr[right] > target){
                    right--;
                } else if(arr[left] + arr[right] < target){
                    left++;
                } else{
                    left++;
                    right--;
                    count++;
                }
            }
        }
        return count;
    }
//    public int longestkSubstr(String s, int k) {
//        // code here
//        char[] c = s.toCharArray();
//        int left = 0;
//        int right = 0;
//        HashMap<Character , Integer> hm = new HashMap<>();
//        while(right < c.length){
//            hm.put(c[right], hm.getOrDefault(hm.get(c[right]), 0) + 1);
//
////            while()
//        }
//    }

    public int removeDuplicates(int[] arr) {
        int j = 0;
        for (int i = 1; i < arr.length; i++) {
            if(arr[i] != arr[j]) {
                j++;
                swap(arr, i, j);
            }
        }
        return j;
    }

    public void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public ArrayList<Integer> max_of_subarrays(int arr[], int k) {
        // Your code here
        ArrayList<Integer> res = new ArrayList<>();
        int end = 0;
        int start =0;
        int max = Integer.MAX_VALUE;

        while(end < arr.length){
            if(arr[end] > max){
                max = arr[end];
            }
            if(end - start +1 == k){
                
            }
        }

        return res;
    }
    public static int minSubArrayLen(int target, int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            nums[i] = nums[i] + nums[i-1];
        }
        int res = 0;
        int sum = 0;
        int curr = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            if(sum >= target){
                res = Math.max(i - curr + 1, res);
                sum = sum - nums[curr];
                curr++;
            }

        }
        return res;
    }

    public int minimumRateToEatBananas(int[] nums, int h) {
    int max = Arrays.stream(nums).max().getAsInt();
    int min = Arrays.stream(nums).min().getAsInt();
    int hrs = -1;
    while (min <=max){
        int mid = (min + max)/2;
        int t = getHrs(nums,mid);
        if(t > h){
            min = mid+1;
        } else if(t < h){
            hrs = t;
            max = mid - 1;
        }
    }
    return hrs;

    }

    public static int getHrs(int[] nums, int mid){
        int hrs = 0;
        for (int i = 0; i < nums.length; i++) {
            hrs = hrs + nums[i]/mid + (nums[i]%mid)>0? 1:0;
        }
        return hrs;
    }
    public static int search(int[] nums, int k) {
    int i = 0, j = nums.length;
        while(i<j){
            int mid = (i + j)/2;
            if(nums[mid] == k){
                return mid;
            }
            if(nums[mid] > k){

            }
            if(nums[mid] < k){

            }
        }
        return -1;
    }

}
