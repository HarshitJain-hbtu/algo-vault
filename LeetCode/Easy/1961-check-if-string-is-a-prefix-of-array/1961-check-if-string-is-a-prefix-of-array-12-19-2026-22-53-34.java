class Solution {
    public boolean isPrefixString(String s, String[] words) {
        //  brut force | Total Time = O(L) (total append) + O(N * L) when creating string + O(M) when .equals method  | space O(L) 
        // we can only create words.legnth prefix string so every time we create one and compare with s and if anyone will match then we just return true otherwise false 
        StringBuilder sb = new StringBuilder();
        for (String str : words){
            sb.append(str);
            if (sb.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
    //  N = words.length (number of strings in words)
    // M = length of s ,   
    //  L = total number of characters across all strings in words (at most N times * max(words[i].length) s
}