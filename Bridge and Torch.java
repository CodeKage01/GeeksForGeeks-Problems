class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        
        int n = times.length;
        int totalTimes = 0;
        
        while(n > 3){
            int first = times[0];
            int second = times[1];
            int last = times[n-1];
            int secondLast = times[n-2];
            
            // way 1
            int way1 = first + 2*second + last;
            
            // way 2
            int way2 = 2*first + secondLast + last;
            
            totalTimes += Math.min(way1, way2);
            
            n = n-2;
        }
        
        if(n == 3){
            totalTimes+= times[0] + times[1] + times[2];
        }else if(n == 2){
            totalTimes+= times[1];
        }else if(n == 1){
            totalTimes+= times[0];
        }
        return totalTimes;
    }
}
