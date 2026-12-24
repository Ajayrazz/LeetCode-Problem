class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int left = 0, right = 0, sum = 0;
        double maxAvg = Double.NEGATIVE_INFINITY;
        while(right < nums.length){
            sum += nums[right];
            while(right - left + 1 > k){
                sum -= nums[left];
                left++;
            }
            if(right - left + 1 == k){
                maxAvg = Math.max(maxAvg, (double) sum / k);
            }
            right++;
        }
        return maxAvg;
    }
}