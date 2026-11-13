
class Solution {
    public int countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int[] freq = new int[100001];
        boolean[] prefix = new boolean[n + 1];

        prefix[0] = true;

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] &&
                            (nums[i] == target[i]);
        }

        int ans = 0;
        int nonZero = 0;
        boolean sorted = true;

        for (int i = n - 1; i >= 0; i--) {

            if (i < n - 1 && target[i] < target[i + 1]) {
                sorted = false;
            }

            int a = nums[i];
            int b = target[i];

            if (freq[a] == 0) nonZero++;
            freq[a]++;
            if (freq[a] == 0) nonZero--;

            if (freq[b] == 0) nonZero++;
            freq[b]--;
            if (freq[b] == 0) nonZero--;

            if (prefix[i] && sorted && nonZero == 0) {
                ans++;
            }
        }

        return ans;
    }
}

