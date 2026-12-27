class Solution {
    public void rotate(int[] nums, int k) {
        // time O(n) but using space O(n)
        int n =  nums.length ;
        // FIX: handle k > n
        k = k % n;

        // copy last k elements
        int [] arr = new int [n];
        int index = n - k;  // starting index or element 
        for (int i = 0 ; i < n ;i++){
            arr[i] = nums[(index + i) % n];
        }
        // copy back to nums
        for (int i = 0;i < n ;i++ ){
            nums[i] = arr[i];
        }
    }
}