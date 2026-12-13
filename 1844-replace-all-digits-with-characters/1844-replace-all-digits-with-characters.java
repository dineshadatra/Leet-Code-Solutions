//Time Complexity - O(n)
//Space Complexity - O(n)
class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length();i++){
            char ch = s.charAt(i);

            if(i%2==0){
                sb.append(ch);
            }
            else{
                int num = Character.getNumericValue(ch);
                char res = (char)(s.charAt(i-1)+num);
                sb.append(res);
            }
        }
        return sb.toString();
    }
}