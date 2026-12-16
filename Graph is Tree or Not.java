class Solution {
    public boolean isTree(int V, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        
        for(int[] edge:edges){
            int u = edge[0];
            int v = edge[1];
            
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        
        boolean[] visited = new boolean[V];
        
        // check cycle
        if(!dfs(0, -1, visited, adj)){
            return false;
        }
        
        // check connectivity
        for(int i=0;i<V;i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    
    private boolean dfs(int node, int parent, boolean[] visited, ArrayList<ArrayList<Integer>> adj){
        visited[node] = true;
        for(int nei:adj.get(node)){
            if(visited[nei] && nei != parent){
                return false;
            }
            if(!visited[nei]){
                if(!dfs(nei, node, visited, adj)){
                    return false;
                }
            }
        }
        return true;
    }
}
