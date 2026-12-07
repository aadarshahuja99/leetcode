class Solution {
    public int findMin(int[] nums) {
        int start = 0;
        int end = nums.length-1;
        int min = Integer.MAX_VALUE;
        while(start <= end)
        {
            int mid = start + (end-start)/2;
            if(nums[start] == nums[mid] && nums[mid] == nums[end])
            {
                min = Math.min(min, nums[mid]);
                start++;
                end--;
                continue;
            }
            // right half is unsorted
            if(nums[mid] > nums[end])
            {
                // check if the min of the sorted half is a potential answer
                min = Math.min(min, nums[start]);
                // move in the unsorted half
                start = mid+1;
            }
            else
            {
                min = Math.min(min, nums[mid]);
                end = mid-1;
            }
        }
        return min;
    }
}