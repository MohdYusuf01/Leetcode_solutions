
import java.util.*;

class Solution {
    public long kSum(int[] nums, int k) {

        long maxSum = 0;

        // Calculate maximum subsequence sum
        for (int num : nums) {
            if (num > 0) {
                maxSum += num;
            }
        }

        // Convert elements to absolute values
        for (int i = 0; i < nums.length; i++) {
            nums[i] = Math.abs(nums[i]);
        }

        // Sort ascending
        Arrays.sort(nums);

        // Max Heap: {sum, index}
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(b[0], a[0])
        );

        long ans = maxSum;

        if (nums.length > 0) {
            pq.offer(new long[]{maxSum - nums[0], 0});
        }

        // Find next k-1 largest sums
        for (int i = 1; i < k; i++) {

            long[] curr = pq.poll();

            long sum = curr[0];
            int index = (int) curr[1];

            ans = sum;

            if (index + 1 < nums.length) {

                // Exclude the next element
                pq.offer(new long[]{
                    sum - nums[index + 1],
                    index + 1
                });

                // Replace current excluded element
                pq.offer(new long[]{
                    sum + nums[index] - nums[index + 1],
                    index + 1
                });
            }
        }

        return ans;
    }
}

