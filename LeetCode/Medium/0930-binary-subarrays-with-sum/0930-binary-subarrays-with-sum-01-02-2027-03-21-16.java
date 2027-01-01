class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        // optimal  | time O(n * n) | space O(1)
        // ques same as count no of subarrays with sum exactly k or count no of subarrays with exactly k odds
        
        return atMostKsum(nums , goal) - atMostKsum(nums , goal -1);
    }
    private int atMostKsum (int [] nums , int k){
        // Handle negative sum edge case
        if (k < 0) {
            return 0;
        }
        int low = 0 , high = 0 ; 
        int count = 0 ;int sum = 0 ;
        while (high < nums.length){
            // expanding the window 
            sum += nums[high];

            // shrink till window is valid 
            while (sum > k){
                sum = sum - nums[low];
                low++;
            }
            // all valid substrings with sum at most k and end at high 
            count = count +  (high - low + 1);
            high++;
        }
        return count;
    }
}