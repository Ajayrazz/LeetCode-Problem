class Solution {
    public int[] productExceptSelf(int[] nums) {
        int countZero = 0;
        for(int n : nums){
            if(n == 0) countZero++;
        }

        if(countZero >= 2){
            Arrays.fill(nums, 0);
            return nums;
        }

        int product = 1;
        for(int num : nums){
            if(num == 0) continue;
            product *= num;
        }

        if(countZero == 1){
            for(int i = 0; i < nums.length; i++){
                if(nums[i] == 0){
                    nums[i] = product;
                }
                else {
                    nums[i] = 0;
                }
            }
        }
        else {
            for(int i = 0; i < nums.length; i++){
                nums[i] = product / nums[i];
            }
        }

        return nums;
    }
}