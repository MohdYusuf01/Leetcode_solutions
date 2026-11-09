
class Solution {
    public int[] distinctDifferenceArray(int[] nums) {

        int n = nums.length;

        int[] suffix = new int[n];
        int[] diff = new int[n];

        boolean[] seen = new boolean[51];

        int count = 0;

        // Calculate distinct suffix elements
        for (int i = n - 1; i >= 0; i--) {

            suffix[i] = count;

            if (!seen[nums[i]]) {
                count++;
                seen[nums[i]] = true;
            }
        }

        // Calculate distinct prefix elements
        boolean[] prefixSeen = new boolean[51];

        int prefixCount = 0;

        for (int i = 0; i < n; i++) {

            if (!prefixSeen[nums[i]]) {
                prefixCount++;
                prefixSeen[nums[i]] = true;
            }

            diff[i] = prefixCount - suffix[i];
        }

        return diff;
    }
}

