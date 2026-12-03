class Solution {
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double[] prefix = new double[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        double[][] dp = new double[k + 1][n + 1];

        for (int i = 1; i <= n; i++) {
            dp[1][i] = prefix[i] / i;
        }

        for (int g = 2; g <= k; g++) {
            for (int i = g; i <= n; i++) {
                for (int j = g - 1; j < i; j++) {
                    double avg = (prefix[i] - prefix[j]) / (i - j);
                    dp[g][i] = Math.max(dp[g][i], dp[g - 1][j] + avg);
                }
            }
        }

        double ans = 0;

        for (int g = 1; g <= k; g++) {
            ans = Math.max(ans, dp[g][n]);
        }

        return ans;
    }
}
