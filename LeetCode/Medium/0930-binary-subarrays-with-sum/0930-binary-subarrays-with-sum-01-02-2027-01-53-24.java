class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        // brut force | time O(n * n) | space O(1)
        // ques same as count no of subarrays with sum exactly k or count no of subarrays with exactly k odds
        // intuation is check all substrings and count all with sum == goal 
        int n = nums.length ;
        int count = 0 ;
        for (int i = 0 ; i < n ;i++){
            int sum = 0 ; 
            for (int j = i ; j < n ;j++){
                // adding element 
                sum = sum + nums[j];

                if (sum == goal){
                    count++;
                }
                if (sum > goal){
                    break ;
                }
            }
        }
        return count;
    }
}