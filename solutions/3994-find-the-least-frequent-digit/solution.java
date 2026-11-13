
class Solution {
    public int getLeastFrequentDigit(int n) {

        int[] freq = new int[10];

        // Count digit frequencies
        while (n > 0) {
            int digit = n % 10;
            freq[digit]++;
            n /= 10;
        }

        int ans = -1;
        int minFreq = Integer.MAX_VALUE;

        // Find least frequent digit
        for (int i = 0; i < 10; i++) {

            if (freq[i] > 0 && freq[i] < minFreq) {
                minFreq = freq[i];
                ans = i;
            }
        }

        return ans;
    }
}

