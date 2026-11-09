
class Solution {
    int n;
    int[][] dp;
    int[] nums;

    public int[] findPermutation(int[] nums) {
        this.n = nums.length;
        this.nums = nums;

        dp = new int[1 << n][n];

        for (int i = 0; i < (1 << n); i++) {
            java.util.Arrays.fill(dp[i], -1);
        }

        int mask = 1; // Start with index 0 fixed
        solve(mask, 0);

        int[] ans = new int[n];
        ans[0] = 0;

        int curr = 0;

        for (int i = 1; i < n; i++) {
            int best = Integer.MAX_VALUE;
            int next = -1;

            for (int j = 1; j < n; j++) {
                if ((mask & (1 << j)) == 0) {

                    int cost = Math.abs(curr - nums[j])
                            + solve(mask | (1 << j), j);

                    if (cost < best) {
                        best = cost;
                        next = j;
                    }
                }
            }

            ans[i] = next;
            mask |= (1 << next);
            curr = next;
        }

        return ans;
    }

    private int solve(int mask, int curr) {

        if (mask == (1 << n) - 1) {
            return Math.abs(curr - nums[0]);
        }

        if (dp[mask][curr] != -1) {
            return dp[mask][curr];
        }

        int minCost = Integer.MAX_VALUE;

        for (int j = 1; j < n; j++) {

            if ((mask & (1 << j)) == 0) {

                int cost = Math.abs(curr - nums[j])
                        + solve(mask | (1 << j), j);

                minCost = Math.min(minCost, cost);
            }
        }

        return dp[mask][curr] = minCost;
    }
}

