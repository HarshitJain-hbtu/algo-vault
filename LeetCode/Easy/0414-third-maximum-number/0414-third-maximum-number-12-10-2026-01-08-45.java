class Solution {
    public int thirdMax(int[] nums) {
        // brut II approach  | time O(n * log n) | space O(1)
        int n = nums.length;
        Arrays.sort(nums);
        int count = 1; 
        int max = nums[n-1];
        for (int i = n-2 ; i >= 0; i--){
            // when there is distinct element then count++ and check when third distinct get then return it 
            if (nums[i] != nums[i + 1]){
                count++;

                if (count == 3){
                    return nums[i];
                }
            }
        }
        return max;
    }
}