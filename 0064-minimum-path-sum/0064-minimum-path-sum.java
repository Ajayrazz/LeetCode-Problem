class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int[][] dp = new int[n][m];

        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(row == 0 && col == 0){
                    dp[row][col] = grid[row][col];
                    continue;
                }

                int up = grid[row][col];
                int left = grid[row][col];

                if(row > 0){
                    up += dp[row - 1][col];
                }
                else {
                    up += (int) Math.pow(10, 9);
                }

                if(col > 0){
                    left += dp[row][col - 1];
                }
                else {
                    left += (int) Math.pow(10, 9);
                }

                //update dp
                dp[row][col] = Math.min(up, left);
            }
        }

        return dp[n - 1][m - 1];
    }
}