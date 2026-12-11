//Time Complexity - O(n)
//Space Complexity - O(1)
//Converging Two pointers
class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length-1;

        int result = Integer.MIN_VALUE;

        while(i<j){
            int min = Math.min(height[i],height[j]);
            int water = min * (j-i);
            if(water>result){
                result = water;
            }
            if(height[i]<height[j]){
                i++;
            }
            else if(height[i]>=height[j]){
                j--;
            }
        }
        return result;
    }
}