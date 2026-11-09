
class Solution {
    public boolean hasSpecialSubstring(String s, int k) {

        int n = s.length();

        for (int i = 0; i <= n - k; i++) {

            char ch = s.charAt(i);
            boolean valid = true;

            // Check whether all k characters are same
            for (int j = i; j < i + k; j++) {
                if (s.charAt(j) != ch) {
                    valid = false;
                    break;
                }
            }

            if (!valid) {
                continue;
            }

            // Check character before substring
            if (i > 0 && s.charAt(i - 1) == ch) {
                continue;
            }

            // Check character after substring
            if (i + k < n && s.charAt(i + k) == ch) {
                continue;
            }

            return true;
        }

        return false;
    }
}

