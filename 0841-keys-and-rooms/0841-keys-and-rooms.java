class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int V = rooms.size();
        boolean[] vis = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        q.offer(0);
        vis[0] = true;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int node : rooms.get(curr)){
                if(!vis[node]){
                    vis[node] = true;
                    q.offer(node);
                }
            }
        }
        for(boolean x : vis){
            if(!x) return false;
        }
        return true;
    }
}