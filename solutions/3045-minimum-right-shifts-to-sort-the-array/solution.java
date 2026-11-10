
class Solution {
    public int minimumRightShifts(List<Integer> nums) {

        int n = nums.size();
        int count = 0;
        int index = -1;

        // Count descending pairs
        for (int i = 0; i < n; i++) {

            if (nums.get(i) > nums.get((i + 1) % n)) {
                count++;
                index = i;
            }
        }

        // More than one descending pair
        if (count > 1) {
            return -1;
        }

        // Already sorted
        if (count == 0) {
            return 0;
        }

        // Minimum right shifts
        return n - 1 - index;
    }
}

