class Solution {
    public int characterReplacement(String s, int k) {
        // Sliding Window | Time O(26 * n) | Space O(1)
        // intuation is instead of calculate for every substring we use sliding window expand window variable window size till our replaceble char <= k and when its > k then we shrink till its not greater than k 
        // we use freq arr to cal max Freq of char of curr substring and then we got replacable char 

        int n = s.length();
        int maxLength = 0;
        int low = 0, high = 0;
        int maxFreq = 0;

        int[] freq = new int[26];
        while (high < n) {
            // cal and updating freq of the curr char 
            freq[s.charAt(high) - 'A']++;
            maxFreq = Math.max(maxFreq,freq[s.charAt(high) - 'A']);

            // replaceble char = currLen - maxFreq 
            while (high - low + 1 - maxFreq > k) {

                freq[s.charAt(low) - 'A']--;
                low++;

                // Recalculate maximum frequency
                maxFreq = 0;
                for (int i = 0; i < 26; i++) {
                    maxFreq = Math.max(maxFreq, freq[i]);
                }
            }
            
            maxLength = Math.max(maxLength, high - low + 1);
            high++;
        }

        return maxLength;
    }
}