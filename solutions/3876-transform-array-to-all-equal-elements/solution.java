
class Solution {

    public boolean canMakeEqual(int[] nums, int k) {

        return check(nums, k, 1) || check(nums, k, -1);
    }

    private boolean check(int[] nums, int k, int target) {

        int n = nums.length;
        int[] arr = nums.clone();

        int operations = 0;

        for (int i = 0; i < n - 1; i++) {

            if (arr[i] != target) {

                // Flip current and next element
                arr[i] *= -1;
                arr[i + 1] *= -1;

                operations++;

                if (operations > k) {
                    return false;
                }
            }
        }

        // Check last element
        return arr[n - 1] == target && operations <= k;
    }
}

