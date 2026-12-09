package Week13_DFS_BFS;

import java.util.ArrayList;

class DirectedGraphCycle {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] state = new int[n];
        for(int i = 0; i < n; i++){
            if(state[i] == 0){
                if(dfs(i, state, adj)){
                    return true;
                }
            }
        }
        return false;
    }
    public boolean dfs(int u, int[] state, ArrayList<ArrayList<Integer>> adj){
        state[u] = 1;
        for(int v : adj.get(u)){
            if(state[v] == 1){
                return true;
            }
            if(state[v] == 0){
                if(dfs(v, state, adj)){
                    return true;
                }
            }
        }
        state[u] = 2;
        return false;
    }
}