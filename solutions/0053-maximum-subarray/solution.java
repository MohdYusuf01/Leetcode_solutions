class Solution {
    public int maxSubArray(int[] nums) {
        return max_SubArray(nums);
    }

    public static int max_SubArray(int[] arr) {
        int current_sum = arr[0];
        int max_sum = arr[0];

        for (int i = 1; i < arr.length; i++) {
            current_sum = Math.max(arr[i], current_sum + arr[i]);
            max_sum = Math.max(max_sum, current_sum);
        }

        return max_sum;
    }

}
