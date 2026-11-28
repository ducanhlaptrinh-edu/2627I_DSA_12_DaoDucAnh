package Week11_ShortestPath;


// Dijkstra's Algorithm in Java

import java.sql.SQLOutput;

public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {
        int count = graph.length;
        int[] edgeTo = new int[count];
        boolean[] visitedVertex = new boolean[count];
        int[] distance = new int[count];
        for (int i = 0; i < count; i++) {
            visitedVertex[i] = false;
            distance[i] = Integer.MAX_VALUE;
            edgeTo[i] = -1;
        }

        // Distance of self loop is zero
        distance[source] = 0;
        for (int i = 0; i < count; i++) {

            // Update the distance between neighbouring vertex and source vertex
            int u = findMinDistance(distance, visitedVertex);
            visitedVertex[u] = true;

            // Update all the neighbouring vertex distances
            for (int v = 0; v < count; v++) {
                if (!visitedVertex[v] && graph[u][v] != 0 && (distance[u] + graph[u][v] < distance[v])) {
                    edgeTo[v] = u;
                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }
        for (int i = 0; i < distance.length; i++) {
            System.out.println(String.format("Distance from %s to %s is %s", source, i, distance[i]));
            Trace(edgeTo, source, i);
            System.out.println();

        }

    }

    // Finding the minimum distance
    private static int findMinDistance(int[] distance, boolean[] visitedVertex) {
        int minDistance = Integer.MAX_VALUE;
        int minDistanceVertex = -1;
        for (int i = 0; i < distance.length; i++) {
            if (!visitedVertex[i] && distance[i] < minDistance) {
                minDistance = distance[i];
                minDistanceVertex = i;
            }
        }
        return minDistanceVertex;
    }

    private static void Trace(int[] edgeTo, int source, int v){
        if(v == source){
            System.out.println(source);
            return;
        }
        Trace(edgeTo, source, edgeTo[v]);
        System.out.print("->" + v);
    }

    public static void main(String[] args) {
        int graph[][] = new int[][]
                {
                        {0, 4, 2, 0, 0, 0},
                        {4, 0, 1, 5, 0, 0},
                        {2, 1, 0, 8, 10, 0},
                        {0, 5, 8, 0, 2, 6},
                        {0, 0, 10, 2, 0, 3},
                        {0, 0, 0, 6, 3, 0}
                };
        Dijkstra T = new Dijkstra();
        T.dijkstra(graph, 0);
    }
}