
class Solution {
    public int findNthDigit(int n) {

        long digitLength = 1;
        long count = 9;
        long start = 1;

        // Find the group containing the nth digit
        while (n > digitLength * count) {

            n -= digitLength * count;

            digitLength++;
            count *= 10;
            start *= 10;
        }

        // Find the actual number
        long number = start + (n - 1) / digitLength;

        // Find the digit position
        int index = (int) ((n - 1) % digitLength);

        String str = String.valueOf(number);

        return str.charAt(index) - '0';
    }
}

