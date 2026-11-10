
import java.util.*;

class Solution {
    public boolean isPossibleToSplit(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            // If frequency exceeds 2, splitting is impossible
            if (map.get(num) > 2) {
                return false;
            }
        }

        return true;
    }
}

