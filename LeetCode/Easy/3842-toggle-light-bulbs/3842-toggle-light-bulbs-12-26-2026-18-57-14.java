class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // optimal approach | time O(n) | space o(n)
        TreeSet<Integer> ans = new TreeSet<>();
        for (int num : bulbs){
            if (ans.contains(num)){
                ans.remove(num);
            }
            else{
                ans.add(num);
            }
        }
        return new ArrayList<>(ans);
    }
}