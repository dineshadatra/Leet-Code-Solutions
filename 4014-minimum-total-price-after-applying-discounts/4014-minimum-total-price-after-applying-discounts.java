class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);

        int i = prices.length-1;
        int j = discounts.length-1;

        double ans = 0;
        while(i>=0){
            if(j>=0){
                ans += (double)(prices[i] * (100 - discounts[j]))/100;
            }
            else{
                ans += prices[i];
            }
            j--;
            i--;

        }
        return ans;
    }
}