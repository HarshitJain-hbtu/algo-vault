class Solution {
    public int secondHighest(String s) {
        // brut force | time o(n) | space O(n)
        Set<Integer> set = new HashSet<>();
        for (char ch : s.toCharArray()){
            if (ch >= '0' && ch <= '9'){
                set.add(ch - '0');
            }
        }
        if (set.size() < 2){
            return -1;
        }
        else {
            int count = 2 ;
            for (int i = 9 ; i >= 0 ; i--){
                if(set.contains(i)){
                    count--;
                    if (count == 0){
                        return i;
                    }
                }
            }
            return -1;
        }
    }
}