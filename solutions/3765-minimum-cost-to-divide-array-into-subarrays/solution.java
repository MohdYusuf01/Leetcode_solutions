
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] p = new long[n + 1];
        long[] q = new long[n + 1];

        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + nums[i];
            q[i + 1] = q[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        long inf = Long.MAX_VALUE / 2;

        java.util.Arrays.fill(dp, inf);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                long current = dp[j]
                    + p[i] * (q[i] - q[j])
                    + (long) k * (q[n] - q[j]);

                dp[i] = Math.min(dp[i], current);
            }
        }

        return dp[n];
    }
}

