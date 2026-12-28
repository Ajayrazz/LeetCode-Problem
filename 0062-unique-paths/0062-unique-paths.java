class Solution {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return Helper(m - 1, n - 1, m, n, dp);
    }

    //Helper Function
    public int Helper(int row, int col, int m, int n, int[][] dp){
        if(row == 0 && col == 0) return 1;
        if(row < 0 || col < 0) return 0;
        if(dp[row][col] != -1) return dp[row][col];
        int up = Helper(row - 1, col, m, n, dp);
        int left = Helper(row, col - 1, m, n, dp);
        //update dp
        return dp[row][col] = up + left;
    }
}