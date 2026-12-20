class Solution {
    public int search(int[] nums, int target) {
        return function(nums, 0, nums.length - 1, target);
    }

    public int function(int[] arr, int low, int high, int target) {
        if (low > high)
            return -1;

        int mid = low + (high - low) / 2;

        if (arr[mid] == target)
            return mid;

        else if (target > arr[mid])
            return function(arr, mid + 1, high, target);

        else
            return function(arr, low, mid - 1, target);
    }
}