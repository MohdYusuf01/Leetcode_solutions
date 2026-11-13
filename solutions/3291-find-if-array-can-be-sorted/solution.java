
class Solution {
    public boolean canSortArray(int[] nums) {

        int prevMax = 0;
        int i = 0;
        int n = nums.length;

        while (i < n) {

            int setBits = Integer.bitCount(nums[i]);

            int min = nums[i];
            int max = nums[i];

            // Find the current group
            while (i < n && Integer.bitCount(nums[i]) == setBits) {

                min = Math.min(min, nums[i]);
                max = Math.max(max, nums[i]);

                i++;
            }

            // Check whether groups can be sorted
            if (min < prevMax) {
                return false;
            }

            prevMax = max;
        }

        return true;
    }
}

