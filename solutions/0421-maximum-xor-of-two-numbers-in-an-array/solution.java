
import java.util.*;

class Solution {

    public int findMaximumXOR(int[] nums) {

        int max = 0;
        int mask = 0;

        for (int i = 30; i >= 0; i--) {

            // Include the current bit
            mask |= (1 << i);

            Set<Integer> set = new HashSet<>();

            // Store all prefixes
            for (int num : nums) {
                set.add(num & mask);
            }

            // Try to set the current bit in max
            int candidate = max | (1 << i);

            // Check whether candidate XOR is possible
            for (int prefix : set) {

                int required = prefix ^ candidate;

                if (set.contains(required)) {
                    max = candidate;
                    break;
                }
            }
        }

        return max;
    }
}

