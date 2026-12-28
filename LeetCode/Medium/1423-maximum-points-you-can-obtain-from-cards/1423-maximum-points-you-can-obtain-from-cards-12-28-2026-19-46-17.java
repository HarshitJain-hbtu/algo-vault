class Solution {
    public int maxScore(int[] nums, int k) {
        // optimal approach -2  | time O(n) | space O(1)
        //intuation - here we use sliding window | as we have to take max points from k cards the points can be pickup either front or back side, (which leaves the least sum of points in the array) so we take n-k window and try to find out the least sum and then we sub from sum of whole arr then we got max points 
        int n = nums.length;
        int left = 0 ; 
        int right = n-k-1;

        int sum = 0 ; 
        for (int i = 0 ;i <= right ; i++){
            sum += nums[i];
        }
        int minSum = sum ;
        
        for (int i = right + 1 ; i < n; i++){
            sum = sum + nums[i] - nums[left];
            left++;

            // update minSum of size n-k window 
            minSum = Math.min(minSum , sum);
        }
        int totalSum = 0 ; 
        for (int i = 0 ; i < n ; i++){
            totalSum += nums[i];
        }
        return totalSum - minSum;
    }
}