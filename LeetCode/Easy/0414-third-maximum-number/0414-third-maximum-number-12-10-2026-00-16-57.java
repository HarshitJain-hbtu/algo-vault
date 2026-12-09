class Solution {
    public int thirdMax(int[] nums) {
        // brut force | time O(n * log n) | space O(n)
        Arrays.sort(nums);
        Set<Integer> set = new HashSet<>();
        int last = nums[nums.length-1];
        int count = 0;
        for (int i = nums.length-1 ;i >= 0 ; i--){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                last = nums[i];
                count++;
            }
            if (count == 3){
                return last ;
            }
        }
        return nums[nums.length -1];
    }
}