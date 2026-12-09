package Week13_DFS_BFS;

class DetectCycleIn2DGrid {
    private static final int[][] dirs = {{-1,0}, {1,0}, {0,-1}, {0,1}};
    public boolean containsCycle(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        for(int r = 0; r < rows; r++){
            for(int c = 0; c < cols; c++){
                if(!visited[r][c]){
                    if(dfs(r, c, rows, cols, -1, -1, grid, visited)){
                        return true;
                    }
                }

            }
        }
        return false;
    }
    private boolean dfs(int r, int c, int rows, int cols, int parentR, int parentC, char[][] grid, boolean[][] visited){
        visited[r][c] = true;
        for(int[] dir : dirs){
            int dr = r + dir[0];
            int dc = c + dir[1];
            if(dr < 0 || dr >= rows || dc < 0 || dc >= cols) continue;
            if(grid[dr][dc] != grid[r][c]) continue;
            if(dr == parentR && dc == parentC) continue;
            if(visited[dr][dc]) return true;
            if(dfs(dr, dc, rows, cols, r, c, grid, visited)){
                return true;
            }
        }
        return false;

    }
}
