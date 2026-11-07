package week7_PriorityQueue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

public class FindTaxicab {
    public static void findVersion1(int n){
        List<Taxicab> list = new ArrayList<>();
        for(int a = 1; a < n; a++){
            for(int b = a; b < n; b++){
                list.add(new Taxicab(a,b));
            }
        }
        Collections.sort(list);

        int count = 1;
        for(int i = 1; i < list.size(); i++){
            Taxicab prev = list.get(i-1);
            Taxicab curr = list.get(i);
            if(prev.getSum() == curr.getSum()){
                count++;
                if(count == 2) {
                    System.out.print(curr.getSum() + " = " + prev);
                }
                System.out.print(" = " + curr);
            }else{
                if(count >=2){
                    System.out.println();
                }
                count = 1;
            }
        }
    }
    public static void findVersion2(int m){
        PriorityQueue<Taxicab> pq = new PriorityQueue<>();
        for(int a = 1; a < m; a++){
            pq.add(new Taxicab(a,a));
        }

        Taxicab prev = new Taxicab(0,0);
        int countt = 1;
        while(!pq.isEmpty()) {
            Taxicab curr = pq.poll();
            if (prev.getSum() == curr.getSum()) {
                countt++;
                if (countt == 2) {
                    System.out.print(curr.getSum() + " = " + prev);
                }
                System.out.print(" = " + curr);
            }else {
                if (countt >= 2) {
                    System.out.println();
                    countt = 1;
                }
            }
            if(curr.getB()+1 < m){
                pq.add(new Taxicab(curr.getA(),curr.getB()+1 ));
            }
            prev = curr;
        }
        if(countt >=2){
            System.out.println();
        }
    }

    public static void main(String[] args) {
        findVersion2(20);
    }
}
