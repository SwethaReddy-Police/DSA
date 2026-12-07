class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int maxsum = Integer.MIN_VALUE;
        int minsum = Integer.MAX_VALUE;

        int currmin = 0;
        int currmax = 0;
        int total = 0;

        for(int i = 0; i < nums.length; i++) {

            currmax = Math.max(nums[i], nums[i] + currmax);
            maxsum = Math.max(currmax, maxsum);

            currmin = Math.min(nums[i], nums[i] + currmin);
            minsum = Math.min(currmin, minsum);

            total += nums[i];
        }

        if(maxsum < 0) {
            return maxsum;
        }

        return Math.max(maxsum, total - minsum);
    }
}