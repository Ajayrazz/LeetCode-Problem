class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return Helper(0, 1, prices, fee, dp);
    }

    //Helper Function
    public int Helper(int index, int buy, int[] prices, int fee, int[][] dp){
        if(index == prices.length) return 0;
        if(dp[index][buy] != -1) return dp[index][buy];
        int profit = 0;
        if(buy == 1){
            profit = Math.max(Helper(index + 1, 1, prices, fee, dp), -prices[index] + Helper(index + 1, 0, prices, fee, dp));
        }
        else {
            profit = Math.max(Helper(index + 1, 0, prices, fee, dp), prices[index] - fee + Helper(index + 1, 1, prices, fee, dp));
        }

        //update dp
        return dp[index][buy] = profit;
    }
}