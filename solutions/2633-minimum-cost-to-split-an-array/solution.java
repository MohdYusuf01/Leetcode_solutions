
class Solution {
    public int minCost(int[] nums, int k) {
        int n = nums.length;

        int[] dp = new int[n + 1];

        // Initialize DP
        for (int i = 0; i <= n; i++) {
            dp[i] = Integer.MAX_VALUE;
        }

        dp[0] = 0;

        // DP calculation
        for (int i = 0; i < n; i++) {

            int[] freq = new int[n];
            int trimCost = 0;

            for (int j = i; j >= 0; j--) {

                int count = ++freq[nums[j]];

                if (count == 2) {
                    trimCost += 2;
                } else if (count > 2) {
                    trimCost++;
                }

                dp[i + 1] = Math.min(
                    dp[i + 1],
                    dp[j] + k + trimCost
                );
            }
        }

        return dp[n];
    }
}

