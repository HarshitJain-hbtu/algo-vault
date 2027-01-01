class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        // optimal approach | time Complex O(n ) | space O(1)
        return atMostOddNum(nums,k) - atMostOddNum(nums, k-1);
    }
    private int atMostOddNum(int[] nums , int k){
        int count = 0 ;
        int low = 0 , high = 0 ;
        int oddCount = 0 ;
        while (high < nums.length){
            if (nums[high] % 2 == 1){
                oddCount++;
            }

            // shrink window size till oddCount > k
            while (oddCount > k){
                if(nums[low] % 2 == 1){
                    oddCount--;
                }
                low++;
            }
            // count all vaild arrays having at most k odds 
            // (high - low + 1) all valid arrys end at high ,here at every step we inc each ele then count all substring we get due to include of that high element 
            count = count + (high - low + 1);
            high++;
        }
        return count;
    }
}