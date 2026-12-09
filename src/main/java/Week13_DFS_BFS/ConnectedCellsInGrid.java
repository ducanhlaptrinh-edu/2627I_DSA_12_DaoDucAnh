package Week13_DFS_BFS;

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
     * Complete the 'connectedCell' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts 2D_INTEGER_ARRAY matrix as parameter.
     */                       //td,tn,tt,u,d,pt,pd,pn
    private static int[] dr = {1,0,-1,-1,1,-1,1,0};
    private static int[] dc = {-1,-1,-1,0,0,1,1,1};

    public static int connectedCell(List<List<Integer>> matrix) {
        int rows = matrix.size();
        int cols = matrix.get(0).size();
        int max = 0 ;
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < rows; c++){
                if(matrix.get(r).get(c) == 1){
                    int cur = dfs(matrix, rows, cols, r, c);
                    max = Math.max(cur, max);
                }
            }
        }
        return max;
    }

    private static int dfs(List<List<Integer>> matrix, int rows, int cols, int r, int c ){
        if(r < 0 || r >= rows || c < 0 || c >= cols || matrix.get(r).get(c) == 0) return 0;
        int size = 1;
        matrix.get(r).set(c, 0);
        for(int i = 0; i < 8; i++){
            int nr = r + dr[i];
            int nc = c + dc[i];
            size += dfs(matrix, rows, cols, nr, nc);
        }
        return size;
    }

}

public class ConnectedCellsInGrid {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<List<Integer>> matrix = new ArrayList<>();

        IntStream.range(0, n).forEach(i -> {
            try {
                matrix.add(
                        Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                                .map(Integer::parseInt)
                                .collect(toList())
                );
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        int result = Result.connectedCell(matrix);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}
