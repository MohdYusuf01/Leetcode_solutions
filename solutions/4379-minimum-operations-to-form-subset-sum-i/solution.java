
import java.util.*;

class Solution {
    public int minOperations(int[] nums, int sum) {

        int INF = 1000000;

        int[] dp = new int[sum + 1];
        Arrays.fill(dp, INF);

        dp[0] = 0;

        for (int num : nums) {

            List<int[]> options = new ArrayList<>();

            // Original value and repeated divisions
            int val = num;
            int cost = 0;

            while (val > 0) {
                if (val <= sum) {
                    options.add(new int[]{val, cost});
                }

                val /= 2;
                cost++;
            }

            // Repeated multiplications
            val = num;
            cost = 0;

            while (val <= sum) {
                // Original value is already included
                if (cost > 0) {
                    options.add(new int[]{val, cost});
                }

                val *= 2;
                cost++;
            }

            // Copy previous DP to ensure each element
            // is used at most once.
            int[] next = dp.clone();

            for (int[] option : options) {

                int value = option[0];
                int operations = option[1];

                for (int s = 0; s + value <= sum; s++) {

                    if (dp[s] != INF) {
                        next[s + value] = Math.min(
                            next[s + value],
                            dp[s] + operations
                        );
                    }
                }
            }

            dp = next;
        }

        return dp[sum] == INF ? -1 : dp[sum];
    }
}

