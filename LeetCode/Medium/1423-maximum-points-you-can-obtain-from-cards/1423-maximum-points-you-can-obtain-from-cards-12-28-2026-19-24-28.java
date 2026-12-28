class Solution {
    public int maxScore(int[] nums, int k) {
        // optimal approach | time O(n) | space O(1)
        //intuation - here at each point i can take either from front or back 
        // so we take k ele all from front and no from back , or k-1 from front or 1 from back like that 
        int n = nums.length;
        int lsum = 0 ;
        int rsum = 0 ; 
        for (int i = 0 ; i < k; i++){
            lsum = lsum + nums[i];
        }
        int maxSum = lsum;
        int rindex = n-1;
        for (int i = k-1 ; i >= 0;i--){
            // now we remove from front and take from back
            lsum = lsum - nums[i];
            rsum = rsum + nums[rindex];
            rindex = rindex - 1;

            // update maxSum with new set of k ele
            maxSum = Math.max(maxSum , lsum + rsum);
        }
        return maxSum;
    }
}