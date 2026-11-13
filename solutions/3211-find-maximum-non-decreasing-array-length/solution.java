
class Solution {
    public int findMaximumLength(int[] nums) {

        int n = nums.length;

        long[] prefix = new long[n + 1];
        long[] last = new long[n + 1];
        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1] + nums[i - 1];
        }

        int[] deque = new int[n + 1];
        int head = 0, tail = 0;

        deque[tail++] = 0;

        for (int i = 1; i <= n; i++) {

            // Move to the last feasible previous partition.
            while (head + 1 < tail &&
                   prefix[deque[head + 1]] + last[deque[head + 1]]
                   <= prefix[i]) {
                head++;
            }

            int j = deque[head];

            dp[i] = dp[j] + 1;
            last[i] = prefix[i] - prefix[j];

            // Maintain increasing candidate values.
            while (head < tail &&
                   prefix[deque[tail - 1]] + last[deque[tail - 1]]
                   >= prefix[i] + last[i]) {
                tail--;
            }

            deque[tail++] = i;
        }

        return dp[n];
    }
}

