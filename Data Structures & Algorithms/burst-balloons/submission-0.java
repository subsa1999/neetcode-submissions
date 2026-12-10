class Solution {
    int[][] dp;

    public int maxCoins(int[] nums) {
        int[] copy = new int[nums.length + 2];

        copy[0] = copy[copy.length - 1] = 1;
        System.arraycopy(nums, 0, copy, 1, nums.length);

        dp = new int[copy.length][copy.length];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        return algo(copy, 0, copy.length - 1);
    }

    int algo(int[] arr, int left, int right) {
        if (right - left <= 1)
            return 0;

        if (dp[left][right] != -1)
            return dp[left][right];

        int best = 0;

        for (int k = left + 1; k < right; ++k) {
            int current = arr[left] * arr[k] * arr[right];

            current += algo(arr, left, k);
            current += algo(arr, k, right);

            best = Math.max(best, current);
        }

        return dp[left][right] = best;
    }
}