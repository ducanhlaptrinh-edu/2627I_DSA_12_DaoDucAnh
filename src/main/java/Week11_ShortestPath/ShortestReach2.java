package Week11_ShortestPath;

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

class Result {

    /*
     * Complete the 'shortestReach' function below.
     *
     * The function is expected to return an INTEGER_ARRAY.
     * The function accepts following parameters:
     *  1. INTEGER n
     *  2. 2D_INTEGER_ARRAY edges
     *  3. INTEGER s
     */
    static class Edge {
        int to;
        int weight;
        public Edge(int to, int weight){
            this.to = to;
            this.weight = weight;
        }
    }

    static class Node implements Comparable<Node>{
        int vertex;
        int dist;
        public Node(int vertex, int dist){
            this.vertex = vertex;
            this.dist = dist;
        }
        @Override
        public int compareTo(Node other){
            return Integer.compare(this.dist, other.dist);
        }
    }




    public static List<Integer> shortestReach(int n, List<List<Integer>> edges, int s) {
        List<List<Edge>> adj = new ArrayList<>(n+1); // edges = vertex + 1;
        for(int i = 0; i <= n; i++){
            adj.add(new ArrayList<>());
        }
        for(List<Integer> e : edges){
            int u = e.get(0);
            int v = e.get(1);
            int w = e.get(2);
            adj.get(u).add(new Edge(v, w));
            adj.get(v).add(new Edge(u, w)); // create edge between u and v and the weight corresponding;
        }
        int[] dist = new int[n+1];
        for(int i = 0; i <= n; i++){
            dist[i] = Integer.MAX_VALUE;
        }

        boolean[] visited = new boolean[n+1];
        for(int i = 0; i < n; i++){
            visited[i] = false;
        }

        PriorityQueue<Node> pq = new PriorityQueue<>();

        pq.add(new Node(s,0));

        dist[s] = 0;

        while(!pq.isEmpty()){
            Node curr = pq.poll();
            int u = curr.vertex;
            if(visited[u]) continue;
            visited[u] = true;

            for(Edge edge : adj.get(u)){
                int v = edge.to;
                int weightTo = edge.weight;
                if(!visited[v] && dist[u] + weightTo < dist[v]){
                    dist[v] = dist[u] + weightTo;
                    pq.add(new Node(v, dist[v]));
                }
            }
        }
        List<Integer> res = new ArrayList<>(n-1);
        for(int i = 1; i <= n; i++){
            if(i == s) continue;
            res.add(dist[i] == Integer.MAX_VALUE ? -1 : dist[i]);
        }
        return res;
    }

}

public class ShortestReach2 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int t = Integer.parseInt(bufferedReader.readLine().trim());

        IntStream.range(0, t).forEach(tItr -> {
            try {
                String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

                int n = Integer.parseInt(firstMultipleInput[0]);

                int m = Integer.parseInt(firstMultipleInput[1]);

                List<List<Integer>> edges = new ArrayList<>();

                IntStream.range(0, m).forEach(i -> {
                    try {
                        edges.add(
                                Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                        .map(Integer::parseInt)
                                        .collect(toList())
                        );
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                });

                int s = Integer.parseInt(bufferedReader.readLine().trim());

                List<Integer> result = Result.shortestReach(n, edges, s);

                bufferedWriter.write(
                        result.stream()
                                .map(Object::toString)
                                .collect(joining(" "))
                                + "\n"
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        bufferedReader.close();
        bufferedWriter.close();
    }
}
