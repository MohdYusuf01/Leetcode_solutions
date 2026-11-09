
class Solution {
    public int largestInteger(int[] nums, int k) {

        int n = nums.length;
        int[] freq = new int[51];

        // Check every subarray of size k
        for (int i = 0; i <= n - k; i++) {

            boolean[] visited = new boolean[51];

            for (int j = i; j < i + k; j++) {

                int num = nums[j];

                // Count each number only once per subarray
                if (!visited[num]) {
                    freq[num]++;
                    visited[num] = true;
                }
            }
        }

        // Find the largest almost missing integer
        for (int i = 50; i >= 0; i--) {

            if (freq[i] == 1) {
                return i;
            }
        }

        return -1;
    }
}

