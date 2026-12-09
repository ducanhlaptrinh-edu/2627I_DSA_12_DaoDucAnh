package Week13_DFS_BFS;

import java.util.HashMap;
import java.util.Map;

class LongestCycleInAGraph {
    public int longestCycle(int[] edges) {
        // code here
        int max = -1;
        int n = edges.length;
        boolean[] visited = new boolean[n];
        for(int i = 0; i < n; i++){
            if(visited[i] == true) continue;
            Map<Integer, Integer> step = new HashMap<>();
            int cnt = 0;
            for(int u = i; u != -1; u = edges[u]){
                if(visited[u] == true){
                    if(step.containsKey(u)){
                        max = Math.max(max, cnt - step.get(u));
                        break;
                    }
                }
                visited[u] = true;
                step.put(u, cnt);
                cnt++;
            }
        }
        return max;
    }
}