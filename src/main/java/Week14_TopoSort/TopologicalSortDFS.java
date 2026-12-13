package Week14_TopoSort;

import java.util.*;

public class TopologicalSortDFS {
    public List<Integer> topoSortDFS(List<List<Integer>> graph, int V){
        int[] state = new int[V];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = 0; i < V; i++){
            if(hasCycle(i, state, graph, stack)){
                return new ArrayList<>();
            }
        }
        List<Integer> res = new ArrayList<>();
        while(!stack.isEmpty()){
            res.add(stack.pop());
        }
        return res;
    }
    private boolean hasCycle(int u, int[] state, List<List<Integer>> graph, Deque<Integer> stack){
        state[u] = 1;
        for(int v : graph.get(u)){
            if(state[v] == 1){
                return true;
            }
            if(state[v] == 0){
                if(hasCycle(v, state, graph, stack)){
                    return true;
                }
            }
        }
        state[u] = 2;
        stack.push(u);
        return false;
    }
}
