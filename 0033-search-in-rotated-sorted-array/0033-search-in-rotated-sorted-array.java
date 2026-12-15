//Time Complexity - O(logn)
//Space Complexity - O(1)
class Solution {
    public int search(int[] nums, int target) {
        int start = 0;
        int end = nums.length -1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(nums[mid]>nums[end]){
                start = mid+1;
            }
            else{
                end = mid;
            }
        }
        int pivot = start;
        if(pivot == 0 || target<nums[0]){
            return BS(nums,pivot,nums.length-1,target);
        }
        else{
            return BS(nums,0,pivot-1,target);
        }
    }

    public int BS(int[] nums,int start,int end,int target){
        while(start<=end){
            int mid = start+(end-start)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid]<target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }
}