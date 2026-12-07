class Solution {
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return coinChangeUtil(n - 1, amount, coins, dp);
    }

    //coinChangeUtil function
    public int coinChangeUtil(int index, int amount, int[] coins, int[][] dp){
        //base case
        if(index == 0){
            if(amount % coins[index] == 0) return 1;
            return 0;
        }

        if(dp[index][amount] != -1) return dp[index][amount];

        int notTake = coinChangeUtil(index - 1, amount, coins, dp);
        int take = 0;
        if(coins[index] <= amount){
            take = coinChangeUtil(index, amount - coins[index], coins, dp);
        }

        //update dp
        return dp[index][amount] = take + notTake;
    }
}