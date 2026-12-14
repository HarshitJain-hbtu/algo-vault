class Solution {
    public boolean validPalindrome(String s) {
        // optimal approach | time O(n) | space O(1)
        // intuation is start checking using two pointer and when first mismatch occurs then either leave left or right char then check for both case , instead of skipping each char one by one 
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            // If characters match, keep moving inward
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                // First mismatch found: try skipping either left or right character
                return isPalindromeRange(s, left + 1, right) || 
                       isPalindromeRange(s, left, right - 1);
            }
        }
        // String is already a valid palindrome with 0 deletions
        return true;

    }
    private boolean isPalindromeRange(String str, int left , int right){
        
        while (left < right){
            
            if (str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}