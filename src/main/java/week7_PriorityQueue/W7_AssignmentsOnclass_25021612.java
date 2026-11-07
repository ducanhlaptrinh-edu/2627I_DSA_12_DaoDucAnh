package week7_PriorityQueue;

import java.util.*;

public class W7_AssignmentsOnclass_25021612 {
    public static void main(String[] args) {
        PriorityQueue<Integer> minPQ = new PriorityQueue<>();
        PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        for(int i = 0; i < N; i++){
            int CurrentNumber = input.nextInt();
            maxPQ.add(CurrentNumber);
            minPQ.add(maxPQ.poll());
            if(maxPQ.size() < minPQ.size()){
                maxPQ.add(minPQ.poll());
            }
            double median_res = 0;
            List<Double> result = new ArrayList<Double>();
            if(maxPQ.size() == minPQ.size()){
                median_res = (minPQ.peek() + maxPQ.peek()) / 2.0;
            }else if(maxPQ.size() > minPQ.size()){
                median_res = maxPQ.peek();
            }
            result.add(median_res);
        }
        input.close();
    }
}
