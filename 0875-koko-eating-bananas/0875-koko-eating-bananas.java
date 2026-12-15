//Time Complexity - O(n log(max number))
//Space Complexity - O(1)
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = piles[0];
        for(int pile : piles){
            max = Math.max(max,pile);
        }

        int start = 1;
        int end = max;

        int ans = max;
        while(start<=end){
            long hours = 0;
            int mid = start + (end-start)/2;
            for(int pile : piles){
                if(pile%mid == 0){
                    hours+= pile/mid;
                }
                else{
                    hours += (pile/mid)+1;
                }
            }
            if(hours>h){
                start = mid+1;
            }
            else{
                ans = Math.min(ans,mid);
                end = mid-1;
            }
            
        }

        return ans;
    }
}