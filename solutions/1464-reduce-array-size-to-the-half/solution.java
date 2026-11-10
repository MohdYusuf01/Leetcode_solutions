
import java.util.*;

class Solution {
    public int minSetSize(int[] arr) {

        // Step 1: Count frequency of each element
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Store frequencies in a list
        List<Integer> freq = new ArrayList<>(map.values());

        // Step 3: Sort frequencies in descending order
        Collections.sort(freq, Collections.reverseOrder());

        // Step 4: Remove elements with highest frequencies first
        int removed = 0;
        int count = 0;
        int half = arr.length / 2;

        for (int f : freq) {
            removed += f;
            count++;

            if (removed >= half) {
                break;
            }
        }

        return count;
    }
}

