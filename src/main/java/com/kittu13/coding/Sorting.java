package com.kittu13.coding;

import java.util.*;

class Sorting {

    static void selectionSort(int[] arr){
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min_index = i;
            for(int j = i+1; j < n; j++){
                if(arr[j] < arr[min_index]){
                    min_index = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }

    static void insertion(int[] arr){
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int k = arr[i];
            int j = i-1;
            while(j>=0 && k < arr[j]){
                arr[j +1] = arr[j];
                j = j -1;
            }
            arr[j+1] = k;
        }
    }

    static void printArray(int[] arr){
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }


    static void mergeSort(int[] arr, int s, int e){
        if(s<e){
            int mid = s + e-1/2;

            mergeSort(arr, s, mid);
            mergeSort(arr, mid+1, e);

            merge(arr, s,mid,e);
        }
    }

    static void merge(int[] arr, int s, int m, int e){
        int x = m - s + 1;
        int y = e -m;

        int L[] = new int[x];
        int M[] = new int[y];
        int k=0;
        for (int i = 0; i < x; ++i)
            L[i] = arr[s + i];
        for (int j = 0; j < y; ++j)
            M[j] = arr[m + 1 + j];
        while(k < x+y && x >0 && y > 0){

        }
    }

    static void quickSort(int[] arr, int s, int e){
        if(s < e){
            int p = sortQuick(arr, s, e);
            quickSort(arr, s, p);
            quickSort(arr, p+1, e);
        }
    }



    static int sortQuick(int[] arr, int s, int e){
        int pivot = arr[e];
        int i = s-1;
        for(int j =s;j<e-2;j++){
            if(arr[j] < pivot){
                i++;
                swap(arr, i,j);
            }
        }
        swap(arr, i+1, e);
        return i+1;

    }
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void heapSort(int arr[]) {
        int n = arr.length;

        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {

            // Move current root to end
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // Call max heapify on the reduced heap
            heapify(arr, i, 0);
        }
    }
//    public List<int[]> mergeOverlap(int[][] arr) {
//       Arrays.sort(arr, (a,b) -> a[0] - b[0]);
//       for(int i=0;i<arr.length;i++){
//           int start = arr[i][0];
//           int end = arr[i][1];
//
//           for(int j = i+1;j< arr.length;j++){
//               if(arr[j][0] < end){
//                   end  = Math.max(end, arr[j][1]);
//               }
//           }
//       }
//    }

    static void heapify(int arr[], int n, int i) {

        // Initialize largest as root
        int largest = i;

        // left index = 2*i + 1
        int l = 2 * i + 1;

        // right index = 2*i + 2
        int r = 2 * i + 2;

        // If left child is larger than root
        if (l < n && arr[l] > arr[largest]) {
            largest = l;
        }

        // If right child is larger than largest so far
        if (r < n && arr[r] > arr[largest]) {
            largest = r;
        }

        // If largest is not root
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // Recursively heapify the affected sub-tree
            heapify(arr, n, largest);
        }
    }
    static void rotateArr(int arr[], int d) {
       int n = arr.length;
       if(d > arr.length)  d = n%d;
       int c = gcd(d, n);
        for (int i = 0; i < c; i++) {
            int curri = i;
            int currelm = arr[i];
            boolean firstpass = true;
            while(firstpass || curri!=i){
                firstpass = false;
                int nexti = (curri - d + n) % n;
                int nexte = arr[nexti];
                arr[nexti] = currelm;
                curri = nexti;
                currelm = nexte;
            }
        }
    }
    public static int longestSubarray(int[] arr, int k) {

        Map<Integer, Integer> hmap = new HashMap<>();
        int maxCount = 0;
        int sum = 0;

        for(int i=0; i<arr.length; i++){
            sum+=arr[i];
            if(sum==k){
                maxCount = Math.max(maxCount, i+1);
            }

            int rem = sum-k;

            if(hmap.containsKey(rem)){
                maxCount = Math.max(maxCount, i-hmap.get(rem));
            }

            if(!hmap.containsKey(sum)){
                hmap.put(sum,i);
            }

        }
        return maxCount;
    }
    static int gcd(int x, int y){
        if(y == 0) return x;
        return gcd(y, x%y);
    }
    public static void main(String[] args){
//        int[] arr = {10, 5, 2, 7, 1, 9, 12, 21, 15, 12, 10, 4};
//
//        System.out.print("Original array: ");
//        printArray(arr);
//
//        heapSort(arr);
//        String str = "aabcbcdbca";
//        System.out.print(findSubString(str));
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        ArrayList<Integer> res = countDistinct(arr, k);
        for(int ele: res)
            System.out.print(ele + " ");
//        longestSubarray(arr, 15);
//        System.out.print("Sorted array: ");
//        printArray(arr);
//        int[][] a = {{7, 8}, {1, 5}, {2, 4}, {4, 6}};
//        Arrays.sort(a, (x,y) -> y[0]-x[0]);
//        Arrays.stream(a).forEach(e -> System.out.println(e[0]));
    }
    public static int findSubString(String str) {
        int ans = str.length();
        boolean[] visited = new boolean[26];
        int d = 0;
        for (int i = 0; i < str.length(); i++) {
            if (visited[str.charAt(i) - 'a'] == false) {
                visited[str.charAt(i) - 'a'] = true;
                d++;
            }
        }
        int[] count = new int[26];
        int c = 0;
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            count[str.charAt(i) - 'a']++;
            if(count[ str.charAt(i) - 'a'] == 1) {
                c++;
            }
            while(c == d && start < i){
                ans = Math.min(ans, i - start + 1);
                count[str.charAt(start) - 'a']--;
                if(count[str.charAt(start) - 'a'] == 0) c--;
                start++;
            }
        }
        return ans;
    }

    static ArrayList<Integer> countDistinct(int arr[], int k) {
        ArrayList<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> count = new HashMap<>();
        int dd = 0;
        for (int i = 0; i < k; i++) {
            count.put(arr[i], count.getOrDefault(arr[i], 0) + 1);
            if (count.get(arr[i]) == 1) dd++;
        }
        res.add(dd);
        for (int j = k; j < arr.length; j++) {
            int start = arr[j - k];
            int end = arr[j];
            if(count.getOrDefault(start, 0) > 1){
                count.put(start, count.get(start) - 1);
            } else {
                count.remove(start);
                dd--;
            }
            if (!count.containsKey(end)){
               dd++;
               count.put(end, 1);
            } else {
                count.put(end, count.get(end) + 1);
            }
            res.add(dd);
        }
        return res;
    }


}
