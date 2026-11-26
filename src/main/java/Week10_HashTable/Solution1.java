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
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'pairs' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts following parameters:
     *  1. INTEGER k
     *  2. INTEGER_ARRAY arr
     */
    public static class MyHashSet{
        private static final int SIZE = 200003;
        private Node[] buckets;

        private static class Node{
            int key;
            Node next;
            public Node(int key, Node next){
                this.key = key;
                this.next = next;
            }
        }
        public MyHashSet(){
            buckets = new Node[SIZE];
        }
        private int hash(int key){
            return (key%SIZE);
        }
        public void add(int key){
            int idx = hash(key);
            Node cur = buckets[idx];
            while(cur != null){
                if(cur.key == key){
                    return;
                }
                cur = cur.next;
            }
            buckets[idx] = new Node(key, buckets[idx]);
        }
        public boolean contains(int key){
            int idx = hash(key);
            Node cur = buckets[idx];
            while(cur != null){
                if(cur.key == key){
                    return true;
                }
                cur = cur.next;
            }
            return false;
        }


    }

    public static int pairs(int k, List<Integer> arr) {
        HashSet<Integer> hS = new HashSet<>();
        for(int x : arr){
            hS.add(x);
        }
        int cnt = 0;
        for(int x : arr){
            int rmd = x+k;
            if(hS.contains(rmd)){
                cnt++;
            }
        }
        return cnt;
    }

}

public class Solution1 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        int n = Integer.parseInt(firstMultipleInput[0]);

        int k = Integer.parseInt(firstMultipleInput[1]);

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int result = Result.pairs(k, arr);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
