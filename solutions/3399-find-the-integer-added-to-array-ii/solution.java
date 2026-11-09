
import java.util.Arrays;

class Solution {
    public int minimumAddedInteger(int[] nums1, int[] nums2) {

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int n = nums1.length;
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < 3; i++) {

            int x = nums2[0] - nums1[i];

            int p = 0;
            int q = 0;

            while (p < n && q < n - 2) {

                if (nums1[p] + x == nums2[q]) {
                    q++;
                }

                p++;
            }

            if (q == n - 2) {
                ans = Math.min(ans, x);
            }
        }

        return ans;
    }
}

