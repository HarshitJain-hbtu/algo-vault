class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // better app  | time O(n * log n) | space o(n)
        List<Integer> list = new ArrayList<>();
        TreeMap<Integer , Integer> map = new TreeMap<>();
        for (int num : bulbs){
            map.put(num , map.getOrDefault(num , 0) + 1);
        }
        for (int key : map.keySet()){
            if (map.get(key) % 2 != 0){
                list.add(key);
            }
        }
        return list;
    }
}