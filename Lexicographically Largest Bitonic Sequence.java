class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        if(n > 2*(r-l) + 1){
            return new int[]{-1};
        }
        
        List<Integer> list = new ArrayList<>();
        // insert peak
        list.add(r);
        
        //reserve at least one element for left side
        
        for(int i=r-1;i>=l && list.size() < n-1;i--){
            list.add(i);
        }
        
        // insert increasing element at the begining
        int value = list.get(0)-1;
        
        while(list.size() < n){
            list.add(0, value);
            value--;
        }
        
        int[] ans = new int[n];
        
        for(int i=0;i<n;i++){
            ans[i] = list.get(i);
        }
        
        return ans;
    }
}
