class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // better approach | Total Time = O(L) (total append) + O(N * L) when creating string + O(M) when .equals method | space O(L) 
        // now we take early exit and only create new string when length equals then check prefix string or not 
        StringBuilder sb = new StringBuilder();
        for (String str : words){
            sb.append(str);
            // Early exit if length exceeds s
            if (sb.length() > s.length()) {
                return false;
            }
            
            // Only convert and compare when lengths are equal
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
        }
        return false;
    }
    //  N = words.length (number of strings in words)
    // M = length of s ,   
    //  L = total number of characters across all strings in words (at most N times * max(words[i].length) s
}