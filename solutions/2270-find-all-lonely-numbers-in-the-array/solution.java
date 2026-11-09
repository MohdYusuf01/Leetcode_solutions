
import java.util.*;

class Solution {
    public List<Integer> findLonely(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency of each number
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        List<Integer> result = new ArrayList<>();

        // Step 2: Check lonely numbers
        for (int num : nums) {

            if (map.get(num) == 1 &&
                !map.containsKey(num - 1) &&
                !map.containsKey(num + 1)) {

                result.add(num);
            }
        }

        return result;
    }
}

