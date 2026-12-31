class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();
        
        for(int num:arr){
            int left = 0;
            int right = tails.size();
            
            while(left < right){
                int mid = left + (right - left)/2;
                if(tails.get(mid) > num){
                    right = mid;
                }else{
                    left = mid+1;
                }
            }
            
            if(left == tails.size()){
                tails.add(num);
            }else{
                tails.set(left, num);
            }
        }
        return tails.size();
    }
}
