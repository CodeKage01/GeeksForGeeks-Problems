class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0;
        int ans = 0;
        long curSum = 0;
        
        Deque<Integer> dq = new ArrayDeque<>();
        
        for(int right=0;right<n;right++){
            curSum+= arr[right];
            while(!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]){
                dq.pollLast();
            }
            dq.offerLast(right);
            
            while(true){
                long operationCount = (long)arr[dq.peekFirst()] * (right-left+1) - curSum;
                if(operationCount <= k){
                    break;
                }
                curSum-=arr[left];
                if(dq.peekFirst() == left){
                    dq.pollFirst();
                }
                left++;
            }
            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}
