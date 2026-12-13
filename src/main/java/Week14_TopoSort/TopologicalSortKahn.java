package Week14_TopoSort;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TopologicalSortKahn {
    public static List<Integer> topoSortKahn(List<List<Integer>> graph, int V){
        // calculating the indegree of any V;
        int[] indegree = new int[V];
        for(int u = 0; u < V; u++){
            for(int v : graph.get(u)){
                indegree[v]++;
            }
        }
        // feeding every vertexes into queue;
        Queue<Integer> queue = new LinkedList<>();
        for(int u = 0; u < V; u++){
            if(indegree[u] == 0){
                queue.add(u);
            }
        }
        // BFS
        List<Integer> res = new ArrayList<>();
        while(!queue.isEmpty()){
            int u = queue.poll();
            res.add(u);
            for(int v : graph.get(u)){
                indegree[v]--;
                if(indegree[v] == 0){
                    queue.add(v);
                }
            }
        }
        // Checking whether a graph has cycles;
        if(res.size() < V){
            System.out.println("This graph has cycles");
            return new ArrayList<>();
        }
        return res;
    }
}
