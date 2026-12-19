class Solution {
    int[] nums;
    int[] dp;

    int help(int i) {
        if (i == 0)
            return nums[0];
        if (i == 1)
            return Math.max(nums[0], nums[1]);
        if (dp[i] != -1)
            return dp[i];
        dp[i] = Math.max(nums[i] + help(i - 2), help(i - 1));
        return dp[i];
    }

    public int rob(int[] nums) {
        if (nums.length == 0)
            return 0;
        dp = new int[nums.length];
        Arrays.fill(dp, -1);
        this.nums = nums;
        return help(nums.length - 1);
    }
}