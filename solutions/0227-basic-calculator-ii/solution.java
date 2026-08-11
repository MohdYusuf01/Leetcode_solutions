class Solution {
    public int calculate(String s) {
        int result = 0;
        int last = 0;
        int num = 0;
        char op = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            if ((c != ' ' && !Character.isDigit(c)) || i == s.length() - 1) {

                switch (op) {
                    case '+':
                        result += last;
                        last = num;
                        break;

                    case '-':
                        result += last;
                        last = -num;
                        break;

                    case '*':
                        last *= num;
                        break;

                    case '/':
                        last /= num;
                        break;
                }

                op = c;
                num = 0;
            }
        }

        return result + last;
    }
}
