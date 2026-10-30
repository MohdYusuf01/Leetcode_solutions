
import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<List<Integer>> result = new ArrayList<>();

        // Each event: [x, height]
        // Negative height = building starts
        // Positive height = building ends
        List<int[]> events = new ArrayList<>();

        for (int[] b : buildings) {
            events.add(new int[]{b[0], -b[2]});
            events.add(new int[]{b[1], b[2]});
        }

        // Sort events by x-coordinate, then by height
        events.sort((a, b) -> {
            int cmp = Integer.compare(a[0], b[0]);
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(a[1], b[1]);
        });

        // Store active heights and their frequencies
        TreeMap<Integer, Integer> heights = new TreeMap<>();
        heights.put(0, 1);

        int prevMax = 0;
        int i = 0;

        while (i < events.size()) {
            int x = events.get(i)[0];

            // Process all events at the same x-coordinate
            while (i < events.size() && events.get(i)[0] == x) {
                int h = events.get(i)[1];

                if (h < 0) {
                    // Building starts
                    int height = -h;
                    heights.put(
                        height,
                        heights.getOrDefault(height, 0) + 1
                    );
                } else {
                    // Building ends
                    int count = heights.get(h);

                    if (count == 1) {
                        heights.remove(h);
                    } else {
                        heights.put(h, count - 1);
                    }
                }

                i++;
            }

            // Current maximum active height
            int currMax = heights.lastKey();

            // Record a key point only when height changes
            if (currMax != prevMax) {
                result.add(Arrays.asList(x, currMax));
                prevMax = currMax;
            }
        }

        return result;
    }
}

