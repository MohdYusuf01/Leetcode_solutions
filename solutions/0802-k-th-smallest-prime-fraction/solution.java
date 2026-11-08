
import java.util.*;

class Solution {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {

        int n = arr.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(
                (long) arr[a[0]] * arr[b[1]],
                (long) arr[b[0]] * arr[a[1]]
            )
        );

        // Initially insert fractions: arr[0] / arr[j]
        for (int j = 1; j < n; j++) {
            pq.offer(new int[]{0, j});
        }

        // Remove the smallest fraction k-1 times
        for (int count = 1; count < k; count++) {

            int[] current = pq.poll();

            int i = current[0];
            int j = current[1];

            // Move to the next possible numerator
            if (i + 1 < j) {
                pq.offer(new int[]{i + 1, j});
            }
        }

        // The top element is the kth smallest fraction
        int[] answer = pq.peek();

        return new int[]{
            arr[answer[0]],
            arr[answer[1]]
        };
    }
}

