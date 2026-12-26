class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        if(n == 0){
            return 0;
        }
        
        // store value and original index
        int[][] pairs = new int[n][2];
        
        for(int i=0;i<n;i++){
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }
        
        // sorr according to values
        Arrays.sort(pairs, (a, b)->Integer.compare(a[0], b[0]));
        
        int count = 1;
        boolean increasing = false;
        
        // check original indices after sorting
        
        for(int i=1;i<n;i++){
            if(pairs[i][1] > pairs[i-1][1]){
                increasing = true;
            }else if(increasing){
                count++;
                increasing = false;
            }
        }
        
        return count;
    }
};
