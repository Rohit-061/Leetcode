class Solution {
    public int maxProfit(int[] prices) {
        int cur = Integer.MAX_VALUE;
        int prof = 0;
        for(int n : prices){
            if(n<cur) cur = n;
            else prof = Math.max(prof,n-cur);
        }
        return prof;
    }
}