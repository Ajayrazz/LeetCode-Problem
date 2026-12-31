class Solution {
    public int minPathSum(int[][] grid) {
        int n = grid.length, m = grid[0].length;
        int[][] dp = new int[n][m];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return minPathUtil(n - 1, m - 1, grid, dp);
    }

    //minPathUtil function
    public int minPathUtil(int row, int col, int[][] grid, int[][] dp){
        if(row == 0 && col == 0) return grid[row][col];
        if(row < 0 || col < 0) return (int) Math.pow(10, 9);
        if(dp[row][col] != -1) return dp[row][col];
        int moveUp = grid[row][col] + minPathUtil(row - 1, col, grid, dp);
        int moveDown = grid[row][col] + minPathUtil(row, col - 1, grid, dp);
        //update dp
        return dp[row][col] = Math.min(moveUp, moveDown);
    }
}