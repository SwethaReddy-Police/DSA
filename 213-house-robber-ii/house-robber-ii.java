class Solution {
    int dp[];

    int find(int[] nums, int idx, int end) {
        if (idx > end) return 0;

        if (dp[idx] != -1) return dp[idx];

        int pick = nums[idx] + find(nums, idx + 2, end);
        int npick = find(nums, idx + 1, end);

        return dp[idx] = Math.max(pick, npick);
    }

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1) return nums[0];

        dp = new int[n];
        Arrays.fill(dp, -1);
        int a = find(nums, 0, n - 2);

        dp = new int[n];
        Arrays.fill(dp, -1);
        int b = find(nums, 1, n - 1);

        return Math.max(a, b);
    }
}