class Solution {
    public int secondHighest(String s) {
        // optimal approach | time o(n) | space O(1)
        int largest = -1 , secondLargest = -1;
        for (char ch : s.toCharArray()){
            if (ch >= '0' && ch <= '9'){
                int digit = ch - '0';
                if (digit > largest){
                    secondLargest = largest;
                    largest = digit ;
                }
                else if (digit > secondLargest && digit != largest){
                    secondLargest = digit ;
                }
            }
        }
        return secondLargest;
    }
}