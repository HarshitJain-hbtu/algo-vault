class Solution {
    public boolean isPrefixString(String s, String[] words) {
        // optimal  approach |time comp O(M) | space O(1) 
        // now we not creating string or using any string builder | now we use two pointer 
        // by one pointer we itrate s and another we itrate each char of words arr 
        int i = 0; // Pointer for string s
        
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                // If s ends in the middle of a word, or characters don't match
                if (i == s.length() || s.charAt(i) != word.charAt(j)) {
                    return false;
                }
                i++;
            }
            
            // If we finished a complete word AND reached the end of s
            if (i == s.length()) {
                return true;
            }
        }
        
        return false;
    }
    //  N = words.length (number of strings in words)
    // M = length of s ,   
    //  L = total number of characters across all strings in words (at most N times * max(words[i].length) s
}