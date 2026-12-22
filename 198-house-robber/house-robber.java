class Solution {
    int dp[];

    public int rob(int[] nums) {

        dp = new int[nums.length];
        Arrays.fill(dp, -1);

        return find(nums, 0);
    }

    int find(int nums[], int idx)
    {
        if(idx >= nums.length)
        {
            return 0;
        }

        if(dp[idx] != -1)
        {
            return dp[idx];
        }

        int pick = nums[idx] + find(nums, idx + 2);

        int npick = find(nums, idx + 1);

        dp[idx] = Math.max(pick, npick);

        return dp[idx];
    }
}