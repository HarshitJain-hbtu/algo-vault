class Solution {
    public int thirdMax(int[] nums) {
        // better approach  | time O(n  + k * log k) | space O(n) where k is the distinct element 
        // intuation first remove all duplicates and then sort in reverse order and return req element 
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        List<Integer> list = new ArrayList<>(set);
        Collections.sort(list, Collections.reverseOrder());

        return list.size() >= 3 ? list.get(2) : list.get(0);
    }
}