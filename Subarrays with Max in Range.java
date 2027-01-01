class Solution {
    public int countSubarrays(int[] arr, int l, int r) {
        int count1 = count(arr, r);
        int count2 = count(arr, l-1);
        return count1-count2;
    }
    
    private int count(int[] arr, int limit){
        int count = 0;
        int len = 0;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i] <= limit){
                len++;
                count+= len;
            }else{
                len = 0;
            }
        }
        return count;
    }
}
