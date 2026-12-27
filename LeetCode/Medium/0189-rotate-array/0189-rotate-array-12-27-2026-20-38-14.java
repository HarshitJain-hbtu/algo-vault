class Solution {
    public void rotate(int[] nums, int k) {
        // time O(n) but using space O(n)
        int n =  nums.length ;
        if (n <= 1){
            return ;
        }
        // FIX: handle k > n
        k = k % n;
        if (k == 0) return;

        // copy last k elements
        int [] arr = new int [n];
        int index = n - k;  // starting index or element 
        for (int i = 0; i < n; i++) {
            arr[i] = nums[index];
            index++;

            if (index == n) {
                index = 0;
            }
        }
        // copy back to nums
        for (int i = 0;i < n ;i++ ){
            nums[i] = arr[i];
        }
    }
}