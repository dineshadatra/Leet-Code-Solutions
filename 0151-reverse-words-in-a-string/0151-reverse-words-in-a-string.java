//Time Complexity - O(n)
//Space Complexity - O(n)
//Two pointers
//Strip and replacing the spaces -> Converting string to array -> Reversing array -> Joining to sentence
class Solution {
    public String reverseWords(String s) {
        s = s.strip().replaceAll("\\s+"," ");
        String[] arr = s.split(" ");
        
        int i = 0;
        int j = arr.length-1;
        while(i<=j){
            String temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            i++;
            j--;
        }

        return String.join(" ",arr);
    }
}