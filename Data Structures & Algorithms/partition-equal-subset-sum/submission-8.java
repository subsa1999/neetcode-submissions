class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int any : nums) sum += any;

        if (sum % 2 != 0) return false;

        // return subsetSum(nums, nums.length - 1, (sum / 2));
        // return subsetSumII(nums, (sum / 2));
        return subsetSumIII(nums, (sum / 2));
    }

    boolean subsetSum(int[] nums, int idx, int target) {
        if (idx < 0) return false;
        if (target == 0) return true;

        return subsetSum(nums, idx - 1, target - nums[idx]) || subsetSum(nums, idx - 1, target);
    }

    boolean subsetSumII(int[] nums, int target) {
        int[][] dp = new int[nums.length + 1][target + 1];

        for (int i = 0; i < dp.length; ++i) {
            dp[i][0] = 1;
        }

        for (int j = 0; j < dp[0].length; ++j) {
            dp[0][j] = 0;
        }
        

        // dp[0][0] == we have no elements and target is also 0, still we choose no solution for this.
        for (int i = 1; i < dp.length; ++i) {
            for (int j = 1; j < dp[0].length; ++j) {
                if (j - nums[i - 1] < 0) continue;

                dp[i][j] = dp[i - 1][j - nums[i - 1]] | dp[i - 1][j];
            }
        }

        return dp[nums.length][target] == 1;
    }

    boolean subsetSumIII(int[] nums, int target) {
        if (nums.length == 0) return false;

        int[] dp = new int[target + 1];
        dp[0] = 1;

        for (int any : nums) {
            for (int j = target; j >= any; --j) {
                dp[j] |= dp[j - any];
            }
        }

        return dp[target] == 1;
    }
}
