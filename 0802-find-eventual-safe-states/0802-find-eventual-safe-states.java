class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans = new ArrayList<>();
        int V = graph.length;
        boolean[] visited = new boolean[V];
        boolean[] pvisited = new boolean[V];
        for(int i=0;i<V;i++){
            if(!visited[i]){
                if(dfs(i , graph , visited , pvisited , ans)) continue;
            }
        }
        Collections.sort(ans);
        return ans;
    }
    private boolean dfs(int curr , int[][] graph , boolean[] visited , boolean[] pvisited , List<Integer> ans){
        visited[curr] = true;
        pvisited[curr] = true;
        for(int node : graph[curr]){
            if(pvisited[node]) return true;
            if(!visited[node]){
                if(dfs(node , graph , visited , pvisited , ans)) return true;
            }
        }
        pvisited[curr] = false;
        ans.add(curr);
        return false;
    }
}