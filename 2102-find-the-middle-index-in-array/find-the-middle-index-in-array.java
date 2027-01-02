class Solution {
    public int findMiddleIndex(int[] nums) {
        int n = nums.length;
        int tsum = 0;
        for(int i=0;i<n;i++){
            tsum += nums[i];
        }
        int leftsum = 0;
        for(int i=0;i<n;i++){
            int rightsum = tsum - leftsum - nums[i];
            if(leftsum == rightsum){
                return i;
            }
            leftsum += nums[i];
        }
        return -1;
    }
}