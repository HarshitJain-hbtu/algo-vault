class Solution {
    public int[] sortArray(int[] nums) {
        //brut force | merge sort ( but not in place )|  time comp O(n * log n) | space o(n)
        return mergeSort(nums);
    }
    private int[] mergeSort(int [] nums){
        // Recursively divides the array into two halves
        if (nums.length < 2){
            return nums;
        }
        int mid = nums.length /2 ;
        int [] left = mergeSort(Arrays.copyOfRange(nums , 0 , mid));
        int [] right = mergeSort(Arrays.copyOfRange(nums, mid , nums.length));

        return merge(left , right);
    }

    private int[] merge (int [] first , int [] second){
        int [] mix = new int [first.length + second.length];

        int i = 0 , j = 0 ,k = 0 ;
        while ( i < first.length && j < second.length){
            if (first[i] < second[j]){
                mix[k++] = first[i];
                i++;
            }
            else {
                mix[k++] = second[j];
                j++;
            }
        }

        while (i < first.length){
            mix[k++] = first[i];
            i++;
        }
        while (j < second.length){
            mix[k++] = second[j];
            j++;
        }

        return mix;
    }
}