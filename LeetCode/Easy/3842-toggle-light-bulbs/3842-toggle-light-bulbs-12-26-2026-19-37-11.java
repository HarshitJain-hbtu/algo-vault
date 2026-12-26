class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       // Optimal approach | Time O(n) | Space O(1)
        boolean[] state = new boolean[101];
        for (int num : bulbs) {
            state[num] = !state[num];
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}