
import java.util.*;

class Solution {

    int[] original;
    Random random;

    public Solution(int[] nums) {

        // Store original array
        original = nums.clone();

        random = new Random();
    }

    public int[] reset() {

        // Return original configuration
        return original.clone();
    }

    public int[] shuffle() {

        // Create a copy of original array
        int[] arr = original.clone();

        // Fisher-Yates Shuffle
        for (int i = arr.length - 1; i > 0; i--) {

            int j = random.nextInt(i + 1);

            // Swap elements
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        return arr;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */
