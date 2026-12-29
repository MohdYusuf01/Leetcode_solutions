class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;

        int[] prerequisites = new int[n];

        for (int[] edge : edges) {
            prerequisites[edge[1]] |= (1 << edge[0]);
        }

        long[] dp = new long[size];
        java.util.Arrays.fill(dp, Long.MIN_VALUE);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == Long.MIN_VALUE) continue;

            int position = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
                int bit = 1 << i;

                if ((mask & bit) == 0 &&
                    (prerequisites[i] & mask) == prerequisites[i]) {

                    int nextMask = mask | bit;

                    long profit = dp[mask] + (long) score[i] * position;

                    dp[nextMask] = Math.max(dp[nextMask], profit);
                }
            }
        }

        return (int) dp[size - 1];
    }
}
