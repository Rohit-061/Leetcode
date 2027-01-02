class Solution {
    public int[] leftRightDifference(int[] nums) {
        int totalsum = 0;
        for(int n : nums){
            totalsum += n;
        }
        int[] res = new int[nums.length];
         int run_sum = 0;
        for(int i=0;i<nums.length;i++){
            int right_sum = totalsum-run_sum-nums[i];
            res[i] = Math.abs(run_sum-right_sum);
            run_sum += nums[i];

        }
        return res;
    }
}