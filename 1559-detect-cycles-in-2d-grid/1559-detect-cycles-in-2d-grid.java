class Solution {
    static int[] diffr = {-1 , 1 , 0 , 0};
    static int[] diffc = {0 , 0 , -1 , 1};
    private boolean dfs(char[][] grid , int r , int c,  int R , int C , boolean[][] visited , int prevr ,int prevc){
        visited[r][c] = true;
        boolean res = false;
        for(int i=0;i<4;i++){
            int ar = r + diffr[i];
            int ac = c + diffc[i];
            if(ar >= 0 && ar < R && ac >= 0 && ac < C && grid[ar][ac] == grid[r][c]){
                if(ar == prevr && ac == prevc) continue;
                else if(visited[ar][ac]) return true;
                else if(dfs(grid , ar , ac, R , C, visited , r , c)) res = true;
                
            }
        }
        return res;
    }
    public boolean containsCycle(char[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        boolean[][] visited = new boolean[R][C];
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(!visited[i][j]){
                    if(dfs(grid , i , j , R , C , visited , -1 , -1)) return true;
                }
            }
        }
        return false;
    }
}