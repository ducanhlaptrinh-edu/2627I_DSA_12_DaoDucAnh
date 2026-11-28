package Week10_HashTable;

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Results {

    /*
     * Complete the 'runningMedian' function below.
     *
     * The function is expected to return a DOUBLE_ARRAY.
     * The function accepts INTEGER_ARRAY a as parameter.
     */
    static class Node implements Comparable<Node>{
        int val;
        int idx;
        Node(int val, int idx){
            this.val = val;
            this.idx = idx;
        }
        @Override
        public int compareTo(Node other){
            if(this.val != other.val){
                return Integer.compare(this.val, other.val);
            }
            return Integer.compare(this.idx, other.idx);
        }
    }

    public static List<Double> runningMedian(List<Integer> a) {
        List<Double> median = new ArrayList<>();
        TreeSet<Node> treeSet = new TreeSet<>();
        Node left = null ;
        Node right = null;
        for(int i = 0; i < a.size(); i++){
            Node curr = new Node(a.get(i), i);
            int prevSize = treeSet.size();
            treeSet.add(curr);
            if(prevSize == 0){
                left = curr;
                right = curr;
            }else if(prevSize % 2 == 0){
                if(curr.compareTo(left) < 0){
                    right = left;
                }else if(curr.compareTo(right) > 0){
                    left = right;
                }else{
                    left = curr;
                    right = curr;
                }
            }else{
                if(curr.compareTo(left) < 0){
                    left = treeSet.lower(left);
                }else{
                    right = treeSet.higher(right);
                }
            }
            double med = (left.val + right.val) / 2.0 ;
            median.add(med);
        }
        return median;
    }

}

public class Solution2{
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int aCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> a = IntStream.range(0, aCount).mapToObj(i -> {
                    try {
                        return bufferedReader.readLine().replaceAll("\\s+$", "");
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<Double> result = Results.runningMedian(a);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining("\n"))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}

