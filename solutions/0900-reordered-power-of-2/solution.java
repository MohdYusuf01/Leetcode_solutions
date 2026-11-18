
class Solution {

    public boolean reorderedPowerOf2(int n) {

        int[] original = countDigits(n);

        for (int i = 0; i <= 30; i++) {

            int power = 1 << i;

            if (matches(original, countDigits(power))) {
                return true;
            }
        }

        return false;
    }

    private int[] countDigits(int num) {

        int[] count = new int[10];

        while (num > 0) {
            int digit = num % 10;
            count[digit]++;
            num /= 10;
        }

        return count;
    }

    private boolean matches(int[] a, int[] b) {

        for (int i = 0; i < 10; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }
}

