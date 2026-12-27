class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        if (m > n) return false;

        int[] left = new int[m + 1];
        int[] right = new int[m + 1];

        left[0] = 0;
        int j = 0;

        for (int i = 0; i < m; i++) {
            while (j < n && t.charAt(j) != s.charAt(i)) {
                j++;
            }

            left[i + 1] = (j == n) ? n + 1 : ++j;
        }

        right[m] = n;
        j = n - 1;

        for (int i = m - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }

            right[i] = (j < 0) ? -1 : j--;
        }

        for (int i = 0; i < m; i++) {
            if (left[i] < right[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
