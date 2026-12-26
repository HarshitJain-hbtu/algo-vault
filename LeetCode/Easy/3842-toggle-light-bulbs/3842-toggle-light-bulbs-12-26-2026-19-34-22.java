class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // more better approach | hashSet + sorting | Time O(n + k * log k) | Space O(n)
        HashSet<Integer> set = new HashSet<>();
        for (int num : bulbs) {
            if (set.contains(num)) {
                set.remove(num);
            } else {
                set.add(num);
            }
        }
        List<Integer> ans = new ArrayList<>(set);
        Collections.sort(ans);

        return ans;
    }
    // in simple list .contains() take O(n) time 
    // in treeset .contains() take log(n) time 
    // in treeMap .put() take log n time 
    // in hashset + sorting .contains() takes O(1)
}