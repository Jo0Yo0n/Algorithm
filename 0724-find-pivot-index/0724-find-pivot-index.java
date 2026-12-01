class Solution {
    public int pivotIndex(int[] nums) {

        for (int i = 1; i < nums.length; i++) {
            nums[i] += nums[i - 1];
        }

        if (nums[nums.length - 1] - nums[0] == 0) return 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[nums.length - 1] - nums[i + 1]) {
                return i + 1;
            }
        }
        if(nums[nums.length - 2] == 0) return nums.length - 1;

        return -1;
    }
}

// 1  7  3  6  5  6
// 1  8 11 17 22 28

// 2 1 -1
// 2  3  2