class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0;
        long res = Long.MAX_VALUE;
        long arr_sum = 0;
        int ans = 0;
        for(int num : nums){
            arr_sum += num;
        }
        for(int i = 0;i<nums.length;i++){
            sum += nums[i];
            long check = Math.abs( sum / (i+1)-(arr_sum - sum) /Math.max(nums.length-i-1,1) );
            if(check < res){
                res = check;
                ans = i;
            }
        }
        return ans;

    }
}