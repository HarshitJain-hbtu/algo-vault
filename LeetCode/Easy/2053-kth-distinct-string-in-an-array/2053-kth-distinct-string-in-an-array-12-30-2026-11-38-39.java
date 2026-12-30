class Solution {
    public String kthDistinct(String[] arr, int k) {
        // brut force | time O(n * n) | space O(1)
        int n = arr.length;
        
        for (int i = 0 ;i < n ;i++){
            String str = arr[i];
            int count = 0 ; 
            for (int j = 0 ; j < n ; j++){
                if (str.equals(arr[j])){
                    count++;
                }
            }
            if (count == 1){
                // we found distinct String then k--
                k--;
            }
            if (k == 0){
                return str;
            }
        }
        return new String ("");
    }
}