class Solution {
    public int longestPalindromeSubseq(String s) {
        return lcs(s, new StringBuilder(s).reverse().toString());
    }

    //lcs function
    public int lcs(String s, String p){
        int n = s.length();
        int[][] dp = new int[n][n];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return lcsUtil(n - 1, n - 1, s, p, dp);
    }

    //lcsUtil function
    public int lcsUtil(int i, int j, String s, String p, int[][] dp){
        if(i < 0 || j < 0) return 0;
        if(dp[i][j] != -1) return dp[i][j];
        if(s.charAt(i) == p.charAt(j)){
            return dp[i][j] = 1 + lcsUtil(i - 1, j - 1, s, p, dp);
        }
        return dp[i][j] = Math.max(lcsUtil(i - 1, j, s, p, dp), lcsUtil(i, j - 1, s, p, dp));
    }
}