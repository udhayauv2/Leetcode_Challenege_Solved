class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] x : edges){
            adj.get(x[1]).add(x[0]);
            adj.get(x[0]).add(x[1]);
        }
        Queue<Integer> q = new LinkedList<>();
        q.offer(source);
        boolean[] visited = new boolean[n];
        visited[source] = true;
        while(!q.isEmpty()){
            int curr = q.poll();
            if(curr == destination) return true;
            for(int node : adj.get(curr)){
                if(!visited[node]) q.offer(node);
                visited[node] = true;
            }
        }
        return false;
    }
}