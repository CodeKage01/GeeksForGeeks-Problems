class Solution {
    public int minSubsets(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int maxFreq = 0;
        
        for(int i=0;i<arr.length;i++){
            int fr = freq.getOrDefault(arr[i], 0) + 1;
            freq.put(arr[i], fr);
            maxFreq = Math.max(maxFreq, fr);
        }
        return maxFreq;
    }
}
