
class Solution {
    public long minimumReplacement(int[] nums) {

        long operations = 0;

        int n = nums.length;

        // Start from the second-last element
        long prev = nums[n - 1];

        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= prev) {
                prev = nums[i];
            } 
            else {

                // Number of parts required
                long parts = (nums[i] + prev - 1) / prev;

                // Operations required
                operations += parts - 1;

                // Maximum allowed value for each part
                prev = nums[i] / parts;
            }
        }

        return operations;
    }
}

