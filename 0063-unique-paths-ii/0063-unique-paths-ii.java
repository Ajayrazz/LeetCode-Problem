class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length, m = obstacleGrid[0].length;
        if(obstacleGrid[0][0] == 1 || obstacleGrid[n - 1][m - 1] == 1) return 0;
        int[][] dp = new int[n][m];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return Helper(n - 1, m - 1, n, m, obstacleGrid, dp);
    }

    //Helper Function
    public int Helper(int row, int col, int n, int m, int[][] obstacleGrid, int[][] dp){
        if(row == 0 && col == 0) return 1;
        if(row < 0 || col < 0 || obstacleGrid[row][col] == 1) return 0;
        if(dp[row][col] != -1) return dp[row][col];
        int up = Helper(row - 1, col, n, m, obstacleGrid, dp);
        int left = Helper(row, col - 1, n, m, obstacleGrid, dp);
        //update dp
        return dp[row][col] = up + left; 
    }
}