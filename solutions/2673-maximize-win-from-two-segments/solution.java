class Solution {
    public int maximizeWin(int[] prizePositions, int k) {

        int n = prizePositions.length;

        int[] dp = new int[n + 1];

        int left = 0;
        int ans = 0;

        for (int right = 0; right < n; right++) {

            // Maintain a valid window of length k
            while (prizePositions[right] -
                   prizePositions[left] > k) {
                left++;
            }

            // Number of prizes in current window
            int count = right - left + 1;

            // Best result using previous non-overlapping window
            ans = Math.max(ans, count + dp[left]);

            // Store maximum prizes covered up to this index
            dp[right + 1] = Math.max(dp[right], count);
        }

        return ans;
    }
}
