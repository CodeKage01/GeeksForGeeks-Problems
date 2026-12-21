class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        int[] diff = new int[n];
        
        for(int[] interval: intervals){
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];
            
            diff[l]+= count;
            if(r+1 < n){
                diff[r+1]-= count;
            }
        }
        
        // calculate prefix sum
        int[] res = new int[n];
        res[0] = diff[0];
        for(int i=1;i<n;i++){
            res[i] = res[i-1] + diff[i];
        }
        
        return res;
    }
}
