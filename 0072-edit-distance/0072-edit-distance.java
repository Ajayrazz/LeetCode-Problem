class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[][] dp = new int[n][m];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return editDistanceUtil(n - 1, m - 1, word1, word2, dp);
    }

    //editDistanceUtil function
    public int editDistanceUtil(int i, int j, String word1, String word2, int[][] dp){
        if(i < 0) return j + 1;
        if(j < 0) return i + 1;

        if(dp[i][j] != -1) return dp[i][j];

        if(word1.charAt(i) == word2.charAt(j)){
            return dp[i][j] = editDistanceUtil(i - 1, j - 1, word1, word2, dp);
        }
        else {
            return dp[i][j] = 1 + Math.min(editDistanceUtil(i - 1, j - 1, word1, word2, dp), Math.min(editDistanceUtil(i - 1, j, word1, word2, dp), editDistanceUtil(i, j - 1, word1, word2, dp)));
        }
    }
}