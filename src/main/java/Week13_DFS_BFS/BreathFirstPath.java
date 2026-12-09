package Week13_DFS_BFS;

// From source vertex s;
// put s onto a FIFO queue and mark s as visited;
// repeat until the queue is empty :
// - remove the least recently added vertex v ;
// - and each of v's unvisited neighbors to the queue and mark them as visited;


import java.util.LinkedList;
import java.util.Queue;

public class BreathFirstPath {
    private boolean[] marked;
    private int[] edgeTo;
    public BreathFirstPath(Graph G, int s) {
        marked = new boolean[G.V()];
        edgeTo = new int[G.V()];
    }
    private void bfs(Graph G, int s){
        Queue<Integer> queue = new LinkedList<>();
        queue.add(s); // distTo = 0;
        marked[s] = true;
        while(!queue.isEmpty()){
            int cur = queue.poll();
            for(int w : G.adj(cur)) { // distTo ++;
                if(!marked[w]){
                    marked[w] = true;
                    edgeTo[w] = cur;
                }
            }
        }
    }
}
