//Time Complexity - O(n)
//Space Complexity - O(1)
//Converging Two pointers
class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int left = 0;
        int right = s.length()-1;
        while(left<=right){
            char ch1 = s.charAt(left);
            char ch2 = s.charAt(right);
            if(Character.isLetterOrDigit(ch1) && Character.isLetterOrDigit(ch2)){
                if(ch1==ch2){
                    left++;
                    right--;
                }
                else{
                    return false;
                }
            }
            else if(!Character.isLetterOrDigit(ch1)){
                left++;
            }
            else if(!Character.isLetterOrDigit(ch2)){
                right--;
            }
        }
        return true;
    }
}