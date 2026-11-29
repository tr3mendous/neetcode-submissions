class Solution {
    public int findMin(int[] nums) {
        var left = 0;
        var right = nums.length - 1;
        var res = nums[0];
        while (left <= right) {
            if (nums[left] < nums[right]){
                return Math.min(res, nums[left]);
            }
            var mid = (left + right) / 2;
            res = Math.min(res, nums[mid]);
            if (nums[left] <= nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return res;
    }
}
