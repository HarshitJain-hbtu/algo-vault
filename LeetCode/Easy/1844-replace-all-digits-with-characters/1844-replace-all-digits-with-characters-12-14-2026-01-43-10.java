class Solution {
    public String replaceDigits(String s) {
        // brut force | time O(n) | space O(n)
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        for (int i = 0 ; i < n ;i = i + 2){ 
            ans.append(s.charAt(i));
            if (i < n-1){
                ans.append(shift(s.charAt(i) , s.charAt(i+1)));
            }    
        }
        return ans.toString();
    }
    private Character shift (char x , char y){
        int num = y - '0';
        char result = (char) (x + num);
        return result;
    }
}