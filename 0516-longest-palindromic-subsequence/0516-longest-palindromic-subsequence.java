class Solution {
    public int longestPalindromeSubseq(String s) {
        return lcs(s, new StringBuilder(s).reverse().toString());
    }

    //lcs function
    public int lcs(String s, String p){
        int[][] dp = new int[s.length()][p.length()];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return Helper(s.length() - 1, p.length() - 1, s, p, dp);
    }

    //Helper Function
    public int Helper(int i, int j, String s, String p, int[][] dp){
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(s.charAt(i) == p.charAt(j)){
            return dp[i][j] = 1 + Helper(i - 1, j - 1, s, p, dp);
        }
        return dp[i][j] = Math.max(Helper(i - 1, j, s, p, dp), Helper(i, j - 1, s, p, dp));
    }
}