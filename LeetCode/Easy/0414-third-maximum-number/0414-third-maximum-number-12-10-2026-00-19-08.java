class Solution {
    public int thirdMax(int[] nums) {
        // brut force | time O(n * log n) | space O(n)
        Arrays.sort(nums);
        Set<Integer> set = new HashSet<>();
        int last = nums[nums.length-1];
        int count = 0;
        // itrate from last 
        for (int i = nums.length-1 ;i >= 0 ; i--){
            // every time when i got distinct number add in set and inc count and update last ele 
            if(!set.contains(nums[i])){
                set.add(nums[i]);
                last = nums[i];
                count++;
            }
            // check every time if count reach 3 then last ele is our ans 
            if (count == 3){
                return last ;
            }
        }
        return nums[nums.length -1];
    }
}