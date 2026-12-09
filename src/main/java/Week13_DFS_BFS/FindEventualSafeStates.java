package Week13_DFS_BFS;

import java.util.ArrayList;
import java.util.List;

class FindEventualSafeStates {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> res = new ArrayList<>();
        int n = graph.length;
        int[] state = new int[n];
        for(int i = 0; i < n; i++){
            if(state[i] == 0){
                dfs(i, state, graph);
            }
            if(state[i] == 2) res.add(i);
        }
        return res;
    }

    // every node has state = 2 is safe;
    private boolean dfs(int u, int[] state, int[][] graph){
        state[u] = 1;
        for(int v : graph[u]){
            if(state[v] == 1){
                return true;
            }
            if(state[v] == 0){
                if(dfs(v, state, graph)){
                    return true;
                }
            }
        }
        state[u] = 2;
        return false;
    }
}
