
import java.util.*;

class Solution {
    public int longestEqualSubarray(List<Integer> nums, int k) {

        HashMap<Integer, List<Integer>> map = new HashMap<>();

        // Store indices of each number
        for (int i = 0; i < nums.size(); i++) {
            map.computeIfAbsent(nums.get(i), x -> new ArrayList<>()).add(i);
        }

        int ans = 0;

        // Process each distinct number
        for (List<Integer> indices : map.values()) {

            int left = 0;

            for (int right = 0; right < indices.size(); right++) {

                // Elements to delete between occurrences
                while (indices.get(right) - indices.get(left)
                        - (right - left) > k) {

                    left++;
                }

                // Number of equal elements retained
                ans = Math.max(ans, right - left + 1);
            }
        }

        return ans;
    }
}

