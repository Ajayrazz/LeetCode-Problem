class Solution {
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][k + 1];
        for(int[][] arr : dp){
            for(int[] row : arr){
                Arrays.fill(row, -1);
            }
        }
        return Helper(0, 1, k, prices, dp);
    }

    //Helper Function
    public int Helper(int index, int buy, int capacity, int[] prices, int[][][] dp){
        if(index == prices.length || capacity == 0) return 0;
        if(dp[index][buy][capacity] != -1) return dp[index][buy][capacity];
        int profit = 0;
        if(buy == 1){
            profit = Math.max(Helper(index + 1, 1, capacity, prices, dp), -prices[index] + Helper(index + 1, 0, capacity, prices, dp));
        }
        else {
            profit = Math.max(Helper(index + 1, 0, capacity, prices, dp), prices[index] + Helper(index + 1, 1, capacity - 1, prices, dp));
        }
        //update dp
        return dp[index][buy][capacity] = profit;
    }
}