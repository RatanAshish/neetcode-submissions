class Solution {
    public int maxProfit(int[] prices) {
        int n= prices.length;
        int left=0, right=1; //left=Buy day, right=Sell day
        int maxProfit=0;
        while(right<n){
           if (prices[right]-prices[left]>maxProfit){
            maxProfit=prices[right]-prices[left];
           }
           if(prices[right]<prices[left]){
            left=right;
           }
           right++;
        }
        return maxProfit;
    }
}
