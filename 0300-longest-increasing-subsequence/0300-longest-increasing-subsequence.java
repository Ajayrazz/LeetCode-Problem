class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[][] dp = new int[n][n + 1];
        for(int[] row : dp){
            Arrays.fill(row, -1);
        }
        return LISUtil(0, -1, nums, dp);
    }

    //LISUtil function
    public int LISUtil(int index, int prevIndex, int[] nums, int[][] dp){
        if(index == nums.length) return 0;
        if(dp[index][prevIndex + 1] != -1) return dp[index][prevIndex + 1];
        int notTake = LISUtil(index + 1, prevIndex, nums, dp);
        int take = 0;
        if(prevIndex == -1 || nums[index] > nums[prevIndex]){
            take = 1 + LISUtil(index + 1, index, nums, dp);
        }
        //update dp
        return dp[index][prevIndex + 1] = Math.max(take, notTake);
    }
}