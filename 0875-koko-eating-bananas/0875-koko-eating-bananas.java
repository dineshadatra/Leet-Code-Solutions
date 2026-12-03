class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long start = 1;
        long end = piles[0];
        for(int pile : piles){
            if(pile>end){
                end = (long)pile;
            }
        }
        long ans = end;
        while(start <= end){
            long mid = (long)(start + (end-start)/2);
            long hours = 0;
            for(long pile : piles){
                hours += (pile+mid-1)/mid;
            }
            if(hours<=h){
                ans = mid;
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        return (int) ans;
    }
}