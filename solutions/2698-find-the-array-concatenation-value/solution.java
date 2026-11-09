
class Solution {
    public long findTheArrayConcVal(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        long sum = 0;

        while (left < right) {

            int b = nums[right];

            int digits = String.valueOf(b).length();

            long concat = nums[left] * (long) Math.pow(10, digits) + b;

            sum += concat;

            left++;
            right--;
        }

        // If one element remains
        if (left == right) {
            sum += nums[left];
        }

        return sum;
    }
}

