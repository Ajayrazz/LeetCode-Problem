class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxOne = 0, countOne = 0;
        for(int num : nums){
            if(num == 0){
                countOne = 0;
            }
            else {
                countOne += 1;
            }
            maxOne = Math.max(maxOne, countOne);
        }
        return maxOne;
    }
}