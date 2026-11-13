
class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {

        for (int i = 0; i < k; i++) {

            int minIndex = 0;

            // Find the first occurrence of minimum value
            for (int j = 1; j < nums.length; j++) {

                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            // Multiply the minimum element
            nums[minIndex] *= multiplier;
        }

        return nums;
    }
}

