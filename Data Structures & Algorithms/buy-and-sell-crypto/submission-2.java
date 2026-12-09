class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int l = 0, r = 1;

        while(l < r && r < prices.length){
            if(prices[r] > prices[l]){
                ans = Math.max(ans, prices[r] - prices[l]);
            }else if(prices[r] < prices[l]){
                l = r;
            }
            
            r++;
        }
        return ans;
    }
}
