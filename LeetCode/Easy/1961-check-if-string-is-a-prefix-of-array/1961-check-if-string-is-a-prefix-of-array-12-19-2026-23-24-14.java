class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // better - 2 approach | Total Time O(M + L) | space O(L) 
        // instead again and again create new string we just use contentEquals() so it cut cost of creating new string 
        StringBuilder sb = new StringBuilder();
        for (String str : words) {            // Runs N times
            sb.append(str);                   // Total across all iterations: O(L)
            if (s.contentEquals(sb)) {        // O(1) length check, O(M) only when lengths match!
                return true;
            }
        }
        return false;
    }
    //  N = words.length (number of strings in words)
    // M = length of s ,   
    //  L = total number of characters across all strings in words (at most N times * max(words[i].length) s
}