
import java.util.*;

class Solution {
    public List<Integer> goodDaysToRobBank(int[] security, int time) {

        int n = security.length;

        List<Integer> result = new ArrayList<>();

        int[] left = new int[n];
        int[] right = new int[n];

        // Count consecutive non-increasing days
        for (int i = 1; i < n; i++) {
            if (security[i] <= security[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Count consecutive non-decreasing days
        for (int i = n - 2; i >= 0; i--) {
            if (security[i] <= security[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Find good days
        for (int i = time; i < n - time; i++) {
            if (left[i] >= time && right[i] >= time) {
                result.add(i);
            }
        }

        return result;
    }
}

