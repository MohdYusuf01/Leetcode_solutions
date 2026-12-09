class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;

        for (int num : nums) sum += num;

        if (sum % k != 0) return false;

        int target = sum / k;
        Arrays.sort(nums);

        int n = nums.length;

        if (nums[n - 1] > target) return false;

        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) continue;

            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) continue;

                int next = dp[mask] + nums[i];

                if (next > target) continue;

                int newMask = mask | (1 << i);
                dp[newMask] = next % target;
            }
        }

        return dp[size - 1] == 0;
    }
}

