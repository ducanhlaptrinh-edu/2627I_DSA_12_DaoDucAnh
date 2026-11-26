package week9_LLRB;

import java.util.Scanner;

public class MaxMinDevideAndConquer {
    public static int min(int[] arr, int l, int r){
        if(l == r) return arr[l];
        if(r-l == 1) return Math.min(arr[l], arr[r]);
        int mid = (l + r) / 2 ;
        return Math.min(min(arr, l, mid), min(arr, mid+1, r));
    }
    public static int max(int[] arr, int l, int r){
        if(l == r) return arr[l];
        if(r-l == 1) return Math.max(arr[l], arr[r]);
        int mid = (l + r) /2 ;
        return Math.max(max(arr, l, mid), max(arr, mid+1, r));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }
        System.out.println("min: " + min(arr, 0, n-1));
        System.out.println("max: " + max(arr, 0, n-1));
    }
}
