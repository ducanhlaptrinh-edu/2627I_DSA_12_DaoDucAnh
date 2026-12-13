package Week14_TopoSort;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Prim_MST {
    private static class Edge implements Comparable<Edge>{
        int to, weight;
        public Edge(int to, int weight){
            this.to = to;
            this.weight = weight;
        }
        @Override
        public int compareTo(Edge other) {
            return Integer.compare(this.weight, other.weight);
        }
    }
    public static int PrimMST(int V, List<List<Edge>> adj){
        boolean[] visited = new boolean[V];
        int[] distTo = new int[V];
        int[] parent = new int[V];
        Arrays.fill(distTo, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.add(new Edge(0,0));
        int total = 0;
        int vertexCount = 0;
        distTo[0] = 0;
        while(!pq.isEmpty()){
            Edge cur = pq.poll();
            int u = cur.to;
            int w = cur.weight;
            if(visited[u] == true){continue;}
            visited[u] = true;
            total += w;
            vertexCount++;
            for(Edge e : adj.get(u)){
                int v = e.to;
                int weightToV = e.weight;
                if(!visited[v] && weightToV < distTo[v]){
                    distTo[v] = weightToV;
                    parent[v] = u;
                    pq.add(new Edge(v, weightToV));
                }
            }
        }
        if(vertexCount < V){return -1;}
        return total;
    }
}
