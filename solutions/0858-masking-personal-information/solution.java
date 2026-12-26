
class Solution {
    public String maskPII(String s) {
        if (s.contains("@")) {
            s = s.toLowerCase();
            int at = s.indexOf('@');

            return s.charAt(0) + "*****" +
                   s.charAt(at - 1) + s.substring(at);
        }

        StringBuilder digits = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                digits.append(ch);
            }
        }

        int country = digits.length() - 10;
        String lastFour = digits.substring(digits.length() - 4);

        StringBuilder result = new StringBuilder();

        if (country > 0) {
            result.append("+");
            for (int i = 0; i < country; i++) {
                result.append("*");
            }
            result.append("-");
        }

        result.append("***-***-").append(lastFour);

        return result.toString();
    }
}

