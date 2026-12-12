//Time Complexity - O(root n)
//Space Complexity - O(1)
//Converging two pointers
class Solution {
    public boolean judgeSquareSum(int c) {
        int i = 0;
        int j = (int) Math.sqrt(c);

        while(i<=j){
            long sum = (long)i*i + (long)j*j;
            if(sum>c){
                j--;
            }
            else if(sum<c){
                i++;
            }
            else{
                return true;
            }
        }
        return false;
    }
}