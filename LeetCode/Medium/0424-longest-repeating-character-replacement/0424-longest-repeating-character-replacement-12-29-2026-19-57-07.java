class Solution {
    public int characterReplacement(String s, int k) {
        // most optimal | Sliding Window | Time O( n) | Space O(1)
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
            // Shrink window
            while (high - low + 1 - maxFreq > k) {

                freq[s.charAt(low) - 'A']--;
                low++;
            }

            maxLength = Math.max(maxLength, high - low + 1);
            high++;
        }

        return maxLength;
    }

    /* 
        We don't recalculate the maximum frequency while shrinking because our objective is to find the maximum possible substring length, rather than maintain a strictly valid window at every step.

        Even if the historical maximum frequency becomes outdated, it only allows us to maintain a previously achievable window length. Once that length reaches maxFreq + k, we cannot achieve a larger length unless we encounter a genuinely higher character frequency. Therefore, avoiding recalculation does not affect the final answer. 
    */ 
}