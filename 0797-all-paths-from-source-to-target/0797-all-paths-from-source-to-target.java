class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        temp.add(0);
        dfs(0 , graph, graph.length-1 , temp ,ans);
        return ans;
    
    }
    public void dfs(int node , int[][] graph , int end , List<Integer> temp , List<List<Integer>> ans){
        if(node == end){
            ans.add(new ArrayList<>(temp));
        }
        for(int num : graph[node]){
            temp.add(num);
            dfs(num , graph , end , temp , ans);
            temp.remove(temp.size()-1);
        }

    }
}