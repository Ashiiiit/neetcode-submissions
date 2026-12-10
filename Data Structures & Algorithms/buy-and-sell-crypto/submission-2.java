class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int min = prices[0];
        for(int high=0;high<prices.length;high++){
            if(prices[high]<min){
                min = prices[high];
            }

            profit = Math.max(profit,prices[high]-min);
        }

        return profit;
        
    }
}
