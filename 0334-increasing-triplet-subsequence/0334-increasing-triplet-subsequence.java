class Solution {
    public boolean increasingTriplet(int[] nums) {
        int minVal1 = Integer.MAX_VALUE, minVal2 = Integer.MAX_VALUE;
        for(int num : nums){
            if(num <= minVal1){
                minVal1 = num;
            }
            else if(num <= minVal2){
                minVal2 = num;
            }
            else {
                return true;
            }
        }
        return false;
    }
}