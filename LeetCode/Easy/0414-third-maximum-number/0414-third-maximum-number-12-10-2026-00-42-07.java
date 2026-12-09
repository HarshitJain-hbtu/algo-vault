class Solution {
    public int thirdMax(int[] nums) {
        // optimised approach  | time O(n) | space O(1)
        long max = Long.MIN_VALUE;
        long secondMax = Long.MIN_VALUE;
        long thirdMax = Long.MIN_VALUE;
        for (int i = 0 ; i < nums.length; i++){
            if (nums[i] > max ){
               thirdMax = secondMax;
               secondMax = max;
               max = nums[i];
            }
            else if (nums[i] > secondMax && nums[i] < max){
                thirdMax = secondMax ;
                secondMax = nums[i];
            }
            else if (nums[i] > thirdMax && nums[i] < secondMax){
                thirdMax = nums[i];
            }
        } 
        return (thirdMax == Long.MIN_VALUE) ?  (int) max : (int) thirdMax;
    }
}