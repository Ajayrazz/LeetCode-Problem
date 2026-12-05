class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int[][] dp = new int[n][m];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return Helper(n - 1, m - 1, text1, text2, dp);
    }

    //Helper Function
    public int Helper(int i, int j, String text1, String text2, int[][] dp){
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        //if character matched
        if(text1.charAt(i) == text2.charAt(j)){
            return dp[i][j] = 1 + Helper(i - 1, j - 1, text1, text2, dp);
        }
        //if character doesn't match
        return dp[i][j] = Math.max(Helper(i - 1, j, text1, text2, dp), Helper(i, j - 1, text1, text2, dp));
    }
}