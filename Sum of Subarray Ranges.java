class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        
        long maxSum = 0;
        long minSum = 0;
        
        Stack<Integer> st = new Stack<>();
        
        int[] left = new int[n];
        int[] right = new int[n];
        
        // previous greater
        for(int i=0;i<n;i++){
            while(!st.empty() && arr[st.peek()] <= arr[i]){
                st.pop();
            }
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        
        st.clear();
        
        // next greater
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()] < arr[i]){
                st.pop();
            }
            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        
        st.clear();
        
        
        for(int i=0;i<n;i++){
            maxSum+= (long)arr[i] * (i-left[i]) * (right[i] - i);
        }
        
        st.clear();
        
        // previous smaller
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && arr[st.peek()] >= arr[i]){
                st.pop();
            }
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        
        st.clear();
        
        // next smaler
        for(int i=n-1;i>=0;i--){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                st.pop();
            }
            right[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        
        for(int i=0;i<n;i++){
            minSum+= (long)arr[i] * (i-left[i]) * (right[i]-i);
        }
        
        return (int)(maxSum-minSum);
    }
}
