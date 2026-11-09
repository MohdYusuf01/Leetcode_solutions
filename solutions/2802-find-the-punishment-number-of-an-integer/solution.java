
class Solution {

    public int punishmentNumber(int n) {

        int sum = 0;

        for (int i = 1; i <= n; i++) {

            int square = i * i;

            if (check(String.valueOf(square), i, 0, 0)) {
                sum += square;
            }
        }

        return sum;
    }

    private boolean check(String s, int target, int index, int sum) {

        if (index == s.length()) {
            return sum == target;
        }

        int num = 0;

        for (int i = index; i < s.length(); i++) {

            num = num * 10 + (s.charAt(i) - '0');

            if (check(s, target, i + 1, sum + num)) {
                return true;
            }
        }

        return false;
    }
}

