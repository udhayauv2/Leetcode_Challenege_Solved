class Solution {
    public int orangesRotting(int[][] mat) {
        int[] dr = {-1 , 1 , 0 , 0};
        int[] dc = {0 , 0 , -1 , 1};
        int R = mat.length;
        int C = mat[0].length;
        Queue<int[]> q = new LinkedList<>();
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(mat[i][j] == 2) q.offer(new int[]{i ,j});
            }
        }
        int time = 0;
        while(!q.isEmpty()){
            int len = q.size();
            boolean is = false;
            for(int i=0;i<len;i++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];
                for(int k=0;k<4;k++){
                    int ar = r + dr[k];
                    int ac = c + dc[k];
                    if(ar >= 0 && ar < R && ac >= 0 && ac < C && mat[ar][ac] == 1){
                        is = true;
                        mat[ar][ac] = 2;
                        q.offer(new int[] {ar , ac});
                    }
                }
            }
            if(is) time++;
        }
        for(int i=0;i<R;i++){
            for(int j=0;j<C;j++){
                if(mat[i][j] == 1) return -1;
            }
        }
        return time;
    }
}