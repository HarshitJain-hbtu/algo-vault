class Solution {
    public int totalFruit(int[] fruits) {
        // optimal approach| time O(n) | space O(1)
        // intuation is use sliding window , instead of checking each substring we use two pointer and use as window , initially expand by pick fruit from each tree while i start and while i got new type of 3rd tree then we shrink window size till our basket have only one type of fruit (map.size() > 2) and while this i update the maxFruit 
        int n = fruits.length;
        int maxFruit = 0 ;
        int low = 0 , high = 0 ;
        HashMap<Integer, Integer> map = new HashMap<>();
        int basketCount = 0 ;
        while (high < n){
            // Add current fruit to the window
            map.put(fruits[high],map.getOrDefault(fruits[high], 0) + 1);

            // Shrink window if more than 2 fruit types
            while (map.size() > 2) {

                map.put(fruits[low], map.get(fruits[low]) - 1);

                // Remove fruit type only when frequency is 0
                if (map.get(fruits[low]) == 0) {
                    map.remove(fruits[low]);
                }

                low++;
            }

            basketCount = high - low + 1;
            maxFruit = Math.max(maxFruit, basketCount);

            high++;
        }

        return maxFruit;
    }
}