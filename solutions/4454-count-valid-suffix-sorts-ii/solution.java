
class Solution {
    public int[] countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        int m = target.length;
        int len = m - n + 1;

        int[] ans = new int[len];
        int[] freq = new int[100001];

        for (int x : nums) freq[x]++;

        for (int i = 0; i < n; i++) {
            freq[target[i]]--;
        }

        int nonZero = 0;
        for (int x = 1; x <= 100000; x++) {
            if (freq[x] != 0) nonZero++;
        }

        // Z algorithm
        int[] s = new int[n + m + 1];

        for (int i = 0; i < n; i++) s[i] = nums[i];
        s[n] = 0;
        for (int i = 0; i < m; i++) s[n + 1 + i] = target[i];

        int[] z = new int[s.length];
        int l = 0, r = 0;

        for (int i = 1; i < s.length; i++) {
            if (i <= r) {
                z[i] = Math.min(r - i + 1, z[i - l]);
            }

            while (i + z[i] < s.length &&
                   s[z[i]] == s[i + z[i]]) {
                z[i]++;
            }

            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }

        // Last increasing position
        int[] lastAsc = new int[m];
        int last = -1;

        for (int i = 0; i < m; i++) {
            if (i + 1 < m && target[i] < target[i + 1]) {
                last = i;
            }
            lastAsc[i] = last;
        }

        for (int k = 0; k < len; k++) {
            if (nonZero == 0) {
                int lcp = Math.min(n, z[n + 1 + k]);

                int minI = 0;

                if (n > 1) {
                    int asc = lastAsc[k + n - 2];
                    minI = Math.max(0, asc - k + 1);
                }

                int maxI = Math.min(lcp, n - 1);

                if (maxI >= minI) {
                    ans[k] = maxI - minI + 1;
                }
            }

            if (k < len - 1) {
                nonZero = update(freq, target[k], 1, nonZero);
                nonZero = update(freq, target[k + n], -1, nonZero);
            }
        }

        return ans;
    }

    private int update(int[] freq, int x, int delta, int count) {
        if (freq[x] != 0) count--;

        freq[x] += delta;

        if (freq[x] != 0) count++;

        return count;
    }
}

