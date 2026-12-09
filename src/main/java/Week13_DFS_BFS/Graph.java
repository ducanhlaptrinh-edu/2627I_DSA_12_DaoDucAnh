package Week13_DFS_BFS;

// adjacency-list graph implementation;
public class Graph {
    private final int V;
    private Bag<Integer>[] adj;
    public Graph(int V) {
        this.V = V;
        adj = (Bag<Integer>[]) new Bag[V];
        for(int i = 0; i < V; i++){
            adj[i] = new Bag<>();
        }
    }
    public int V(){
        return V;
    }

    public void addEdge(int v, int w){
        adj[v].add(w);
        adj[w].add(v);
    }
    public Iterable<Integer> adj(int v){
        return adj[v];
    }
    public int maxDegree(Graph G){
        int max = 0;
        for(int v = 0; v < G.V(); v++){
            if(degree(G, v) > max){
                max = degree(G, v);
            }
        }
        return max;
    }
    private int degree(Graph G, int v){
        int cnt = 0;
        for(int k : G.adj[v]){
            cnt++;
        }
        return cnt;
    }
    public int numberOfSelfLoops(Graph G){
        int cnt = 0;
        for(int v = 0; v < G.V(); v++){
            for(int w : G.adj(v)){
                if(v == w) cnt++;
            }
        }
        return cnt/2; // each edge counted twice;
    }
}
