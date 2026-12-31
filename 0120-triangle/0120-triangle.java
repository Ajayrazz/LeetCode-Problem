class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        Integer[][] dp = new Integer[n][n];
        return Helper(0, 0, n, triangle, dp);
    }

    //Helper Function
    public int Helper(int row, int col, int n, List<List<Integer>> triangle, Integer[][] dp){
        //base case
        if(dp[row][col] != null) return dp[row][col];
        if(row == n - 1) return triangle.get(row).get(col);
        int move_down = triangle.get(row).get(col) + Helper(row + 1, col, n, triangle, dp);
        int move_diag = triangle.get(row).get(col) + Helper(row + 1, col + 1, n, triangle, dp);
        //update dp
        return dp[row][col] = Math.min(move_down, move_diag);
    }
}