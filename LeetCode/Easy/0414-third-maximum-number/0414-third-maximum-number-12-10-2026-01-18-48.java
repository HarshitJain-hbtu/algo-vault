class Solution {
    public int thirdMax(int[] nums) {
        // more better approach  | time O(n log3 = n) | space O(1) 
        // intuation treeset automatically remove duplicates and then also store in sorted order 
        TreeSet<Integer> set = new TreeSet<>();

        for (int num : nums) {
            set.add(num);

            // when set size > 3 then remove most small 
            if (set.size() > 3) {
                set.pollFirst();
            }
        }

        return set.size() == 3 ? set.first() : set.last();
    }
}