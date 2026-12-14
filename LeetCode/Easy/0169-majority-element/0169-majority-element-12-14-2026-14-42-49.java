class Solution {
    public int majorityElement(int[] nums) {
        // better approach time O(n) and space O(n)
        // here we put ele in map and find freq as well and during iteration we also check for current element if freq > n/2 then we got our answer , hence no need to itrate all elements 
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for (int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);

            if (map.get(num) > n/2){
                return num;
            }
        }
        return -1;
        
    }
}