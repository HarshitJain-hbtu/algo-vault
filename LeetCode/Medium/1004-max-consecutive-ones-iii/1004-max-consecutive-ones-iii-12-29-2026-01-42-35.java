class Solution {
    public int longestOnes(int[] nums, int k) {
        // better  approach | time O(n * log n) | space O(n)
        // intuation is instead of checking every substring we cal prefixZero[i] for each index indicates  how many zero apprears before index i,then for every index as starting of substring we get suitable farthest end in log n time bcz zero inc as we move right in monotinic order 
        int n = nums.length;
        int[] prefixZero = new int[n + 1];
 
        // Store the number of zeroes before every position.
        for (int i = 0; i < n; i++) {
            prefixZero[i + 1] =
                prefixZero[i] + (nums[i] == 0 ? 1 : 0);
        }
 
        int maxLength = 0;
 
        // Try every index as the beginning of the subarray.
        for (int start = 0; start < n; start++) {
            int low = start;
            int high = n - 1;
            int farthest = start - 1;
 
            // Find the farthest end containing at most k zeroes.
            while (low <= high) {
                int mid = low + (high - low) / 2;
 
                int zeroCount =
                    prefixZero[mid + 1] -
                    prefixZero[start];
 
                // A valid midpoint allows searching farther right.
                if (zeroCount <= k) {
                    farthest = mid;
                    low = mid + 1;
                }
 
                // Too many zeroes require a shorter range.
                else {
                    high = mid - 1;
                }
            }
 
            // Update only when a valid ending exists.
            if (farthest >= start) {
                maxLength = Math.max(
                    maxLength,
                    farthest - start + 1
                );
            }
        }
 
        return maxLength;
    }
}