class Solution {
    static int[] rdiff = {-1, 1 , 0 , 0};
    static int[] cdiff = {0 , 0 ,-1 ,1};
    public int maxAreaOfIsland(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int max = 0;
        boolean[][] visited = new boolean[R][C];
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(grid[i][j] == 1 && !visited[i][j]){
                    max = Math.max(max , dfs(grid , visited , i , j , R , C , 1));
                }
            }
        }
        return max;
    }
    private int dfs(int[][] grid , boolean[][] visited , int r ,int c , int R , int C, int count){
        visited[r][c] = true;
        for(int i=0;i<4;i++){
            int ar = r + rdiff[i];
            int ac = c + cdiff[i];
            if(ar >= 0 && ar < R && ac >= 0 && ac < C && grid[ar][ac] == 1 && !visited[ar][ac]){
                count++;
                count = dfs(grid , visited , ar , ac , R , C , count);
            }
        }
        return count;
    }
}