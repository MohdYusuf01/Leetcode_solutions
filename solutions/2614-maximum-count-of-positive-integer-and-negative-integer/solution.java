
class Solution {
    public int maximumCount(int[] nums) {
        int n = nums.length;

        int firstNonNegative = lowerBound(nums, 0);
        int firstPositive = lowerBound(nums, 1);

        int neg = firstNonNegative;
        int pos = n - firstPositive;

        return Math.max(neg, pos);
    }

    private int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }
}

