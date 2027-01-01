class Solution {
    public int numberOfSubstrings(String s) {
        // optimal approach | time O(n) | space O(1)
        // instead of check all substring we maintain a variable size window using two pointer , when we got all req char then count all subs possible with that start char and then shrink window size again and again till invalid and each time we count all substring with that starting char 
        int n = s.length();
        int low = 0 , high = 0 ; 
        int [] arr = new int [3];
        int count = 0 ; 
        while (high < n){

            // Expand the window
            arr[s.charAt(high) - 'a']++;

            // Shrink while window contains all three characters
            while (arr[0] > 0 && arr[1] > 0 && arr[2] > 0) {

                // Count all possible valid substrings
                count = count + (n - high);

                arr[s.charAt(low) - 'a']--;
                low++;
            }

            high++;
        }
        
        return count;
    }
}