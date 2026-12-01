
class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        // Check possible subset sizes
        for (int k = 1; k <= n / 2; k++) {
            if ((sum * k) % n == 0) {

                int target = (sum * k) / n;

                boolean[][] dp = new boolean[k + 1][target + 1];
                dp[0][0] = true;

                for (int num : nums) {
                    for (int count = k; count >= 1; count--) {
                        for (int s = target; s >= num; s--) {
                            dp[count][s] |= dp[count - 1][s - num];
                        }
                    }
                }

                if (dp[k][target]) {
                    return true;
                }
            }
        }

        return false;
    }
}

