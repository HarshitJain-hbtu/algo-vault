class Solution {
    public int secondHighest(String s) {
        // better force | time o(n) | space O(1)
        int [] arr = new int[10];
        Arrays.fill(arr , -1);
        for (char ch : s.toCharArray()){
            if (ch >= '0' && ch <= '9'){
                arr[ch - '0']++;
            }
        }
        int count = 2 ;
        for (int i = 9 ; i >= 0 ; i--){
            if(arr[i] != -1){
                count--;
                if (count == 0){
                    return i;
                }
            }
        }
        return -1;
    }
}