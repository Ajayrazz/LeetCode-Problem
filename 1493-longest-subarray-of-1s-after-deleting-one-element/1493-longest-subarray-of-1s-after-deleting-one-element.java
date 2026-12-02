class Solution {
    public int longestSubarray(int[] nums) {
        int left = 0, right = 0, zeros = 0, maxLen = 0;
        while(right < nums.length){
            if(nums[right] == 0){
                zeros += 1;
                while(zeros > 1){
                    int value = nums[left];
                    if(value == 0){
                        zeros -= 1;
                    }
                    left++;
                }
            }
            maxLen = Math.max(maxLen, right - left + 1);
            right++;
        }
        return maxLen - 1;
    }
}