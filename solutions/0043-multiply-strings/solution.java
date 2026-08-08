class Solution {
    public String multiply(String num1, String num2) {

        // Edge case: if either number is 0
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();

        // Maximum possible number of digits is m + n
        int[] result = new int[m + n];

        // Multiply every digit with every digit
        for (int i = m - 1; i >= 0; i--) {

            for (int j = n - 1; j >= 0; j--) {

                int digit1 = num1.charAt(i) - '0';
                int digit2 = num2.charAt(j) - '0';

                int product = digit1 * digit2;

                int position = i + j + 1;
                int carryPosition = i + j;

                int sum = product + result[position];

                result[position] = sum % 10;
                result[carryPosition] += sum / 10;
            }
        }

        // Convert result array to String
        StringBuilder sb = new StringBuilder();

        int i = 0;

        // Skip leading zeros
        while (i < result.length && result[i] == 0) {
            i++;
        }

        while (i < result.length) {
            sb.append(result[i]);
            i++;
        }

        return sb.toString();
    }
}
