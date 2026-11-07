package week5_week6_MergeSort_QuickSort;

public class QuickSortLomuto {
    public static void sort(Comparable[] a){
        sort(a, 0, a.length-1);
    }

    public static void exch(Comparable[] a, int i, int j){
        Comparable tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
    public static boolean less(Comparable i, Comparable j) {
        return i.compareTo(j) < 0;
    }

    public static int partition(Comparable[] a, int lo, int hi){
        int i = lo - 1;
        Comparable pivot = a[hi];
        for(int j = lo; j < hi; j++){
            if(less(a[j], pivot )){
                i++;
                exch(a, i, j);
            }
        }
        exch(a, i+1, hi);
        return i+1;
    }
    public static void sort(Comparable[] a, int lo, int hi){
        if(hi <= lo) return;
        int j = partition(a,lo,hi);
        sort(a,lo,j-1);
        sort(a,j+1,hi);
    }

}
