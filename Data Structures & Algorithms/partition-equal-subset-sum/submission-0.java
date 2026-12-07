class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int any : nums) sum += any;

        if (sum % 2 != 0) return false;

        return subsetSum(nums, nums.length - 1, (sum / 2));
    }

    boolean subsetSum(int[] nums, int idx, int target) {
        if (idx < 0) return false;
        if (target == 0) return true;

        return subsetSum(nums, idx - 1, target - nums[idx]) || subsetSum(nums, idx - 1, target);
    }
}
