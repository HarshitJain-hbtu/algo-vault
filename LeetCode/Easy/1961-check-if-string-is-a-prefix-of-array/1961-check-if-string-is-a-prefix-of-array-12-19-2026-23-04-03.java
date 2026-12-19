class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // better approach | Total Time = O(W) (total append) till s.length() pushes it  + O(M) when .equals method, then overall time           O(M + W ) | space O(M + W) 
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