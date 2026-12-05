class Solution {
    private boolean bfs(int[][] graph , int start,  int[] color){
        color[start] = 0;
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int node : graph[curr]){
                if(color[node] == -1){
                    color[node] = 1-color[curr];
                    q.offer(node);
                }
                if(color[node] == color[curr]) return false;
            }
        }
        return true;
    }
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int[] color = new int[V];
        for(int i=0;i<V;i++) color[i] = -1;
        for(int i=0;i<V;i++){
            if(color[i] == -1){
                if(!bfs(graph , i, color)) return false;
            }
        }
        return true;
    }
}