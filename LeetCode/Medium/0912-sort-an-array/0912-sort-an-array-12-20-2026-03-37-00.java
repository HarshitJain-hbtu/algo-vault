class Solution {
    public int[] sortArray(int[] nums) {
        // optimal approach (merge sort in place) | time O(n * logn) | space O(n) but it takes less space bcz we use pointers instead of using copy of arr 
        mergeSortInPlace(nums , 0 , nums.length);
        return nums;
    }
    private void mergeSortInPlace(int []nums , int s , int e){
        // base case when only one ele remaining 
        if (e - s <= 1){
            return;
        }
        // now calculate mid 
        int mid = s + (e-s)/2;

        mergeSortInPlace(nums , s , mid);
        mergeSortInPlace(nums , mid , e);

        // now when we get both arr of size one now we merge (basically we use pointer instead of copying that part of arr)
        mergeInPlace(nums , s , mid , e);    // this part is sort the actual arr from s to e (execlusie)
    }

    private void mergeInPlace(int [] nums , int s , int mid , int e){
        // now we need extra arr of size e-s to store the sorted result of merging arr
        int [] mix = new int [e-s];

        int i = s ; 
        int j = mid ;
        int k = 0 ;

        while (i < mid && j < e){
            if (nums[i] < nums[j]){
                mix[k] = nums[i];
                i++;
            }
            else{
                mix[k] = nums[j];
                j++;
            }
            k++;
        }

        while (i < mid){
            mix[k] = nums[i];
            k++;
            i++;
        }
        while (j < e){
            mix[k] = nums[j];
            k++;
            j++;
        }

        // till now mix arr contain sorted result of mergeing part so modify orignial part 
        for (int l = 0 ; l < mix.length;l++){
            nums[s + l] = mix[l];
        }
    }
}