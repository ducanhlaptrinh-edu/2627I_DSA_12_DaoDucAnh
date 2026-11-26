package Week10_HashTable;

import java.util.*;

public class missingNumber {
    public static List<Integer> missingNumber(int[] arr, int[] brr){
        int i = 0, j = 0;
        Arrays.sort(arr);
        Arrays.sort(brr);
        List<Integer> res = new ArrayList<>();
        while(j < brr.length){
            if(arr[i] == brr[j]){
                i++;
                j++;
            }else{
                int cur = brr[j];
                if(res.isEmpty() || cur != res.get(res.size()-1)){
                    res.add(cur);
                }
            }
        }
        return res;
    }
    // time complexity : O(nlogn + mlogm);
    public static List<Integer> missingNumber2(int[] arr, int[] brr){
        List<Integer> res = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int k : brr){
            map.put(k, map.getOrDefault(k, 0) + 1);
        }
        for(int k : arr){
            map.put(k, map.get(k) -1);
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() > 0){
                res.add(entry.getKey());
            }
        }
        Collections.sort(res);
        return res;
    }
    // time complexity : O(n + m + klogk) ; k is the number of elements in res;
    public static List<Integer> missingNumber3(int[] arr, int[] brr){
        List<Integer> res = new ArrayList<>();
        int minValue = Integer.MAX_VALUE;
        for(int k : brr){
            if(minValue > k){
                minValue = k;
            }
        }
        int[] count = new int[101];
        for(int k : brr){
            count[k - minValue]++;
        }
        for(int k : arr){
            count[k - minValue]--;
        }
        for(int i = 0; i < count.length; i++){
            if(count[i] > 0){
                res.add(i + minValue);
            }
        }
        return res;
    }
    // time complexity : O(n + m + R) ; R <= 100 ;
}
