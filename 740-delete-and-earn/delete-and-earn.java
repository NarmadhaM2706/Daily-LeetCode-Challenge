class Solution {
    int[] points;
    public int deleteAndEarn(int[] nums) {
        int n = nums.length;
        int max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);
        }
        points = new int[max + 1];
        for (int ele : nums)
            points[ele] += ele;
        int[] dp = new int[max + 1];
        dp[0] = points[0];
        dp[1] = Math.max(points[0], points[1]);
        for (int i = 2; i <= max; i++) {
            dp[i] = Math.max(points[i] + dp[i - 2], dp[i - 1]);
        }
        return dp[max];

    }
}