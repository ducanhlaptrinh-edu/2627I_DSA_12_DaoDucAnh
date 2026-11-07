package week4_sorts;

public class CountingSort{
    public static void countingSort(int[] arr){
        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        int[] count = new int[max+1];
        int[] output = new int[arr.length];
        for(int a : arr){
            count[a]++;
        }
        for(int i = 1; i <= max; i++){
            count[i] += count[i-1];
        }
        for(int i = arr.length-1; i >= 0; i--){
            int val = arr[i];
            output[count[val] -1] = val; // 1-based -> 0-based;
            count[val]--;
        }
        for(int i = 0; i < arr.length; i++){
            arr[i] = output[i];
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String[] args) {
        int[] a = {1,4,6,2,2,1,2,4,5};
        countingSort(a);
    }
}
