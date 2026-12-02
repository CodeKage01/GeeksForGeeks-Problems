class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {
        // code here
        int n = adj.size();
        int[] color = new int[n];
        Arrays.fill(color, -1);
        
        for(int i=0;i<n;i++){
            if(color[i] == -1){
                if(!dfs(i, 0, color, adj)){
                    return false;
                }
            }
        }
        return true;
    }
    
    private boolean dfs(int node, int curColor, int[] color, ArrayList<ArrayList<Integer>> adj){
        color[node] = curColor;
        for(int nei:adj.get(node)){
            if(color[nei] == -1){
                if(!dfs(nei, 1-curColor, color, adj)){
                    return false;
                }
            }else if(color[nei] == curColor){
                return false;
            }
        }
        return true;
    }
}
