class Solution {
    public int longestOnes(int[] nums, int k) {
        // optimal approach | time O(n) | space O(1)
        // intuation is instead of checking every substring use sliding window approach , take var size window and expand to right till condition of zerocount doesn't exceed k and cal and update maxLen and when exceed then shrink the window from left till condn valid  
        int n = nums.length;
        int maxLen = 0 ; 
        int low = 0 , high = 0 ;
        int zeroCount = 0 ;
        while (high < n){
            // if curr ele is zero 
            if (nums[high] == 0){
                zeroCount++;
                if(zeroCount > k){
                    // then shrink low till at least one zero remove or zerocount == k 
                    while (zeroCount != k){
                        if (nums[low] == 0){
                            zeroCount--;
                        }
                        low = low + 1;
                    }
                }
            }
            // if curr ele is 1 then easily cal len and update maxLen
            int len = high - low + 1;
            maxLen = Math.max(maxLen , len);
            high++;
        }
        return maxLen;
    }
}