class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right-left) / 2 ; //average
            if(nums[mid] == target){
                return mid;
            }

            if(nums[mid] < target){
                left = mid + 1; //too small, move to other half
            }

            if(nums[mid] > target){
                right = mid - 1; //too big, move to other half
            }
        }

        return -1;
    }
}