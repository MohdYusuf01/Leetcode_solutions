
class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();

        // Combine original string, separator, and reversed string
        String combined = s + "#" + rev;

        int[] lps = new int[combined.length()];

        // Build the LPS array using KMP
        for (int i = 1; i < combined.length(); i++) {
            int j = lps[i - 1];

            while (j > 0 && combined.charAt(i) != combined.charAt(j)) {
                j = lps[j - 1];
            }

            if (combined.charAt(i) == combined.charAt(j)) {
                j++;
            }

            lps[i] = j;
        }

        // Longest palindromic prefix length
        int longestPrefix = lps[combined.length() - 1];

        // Add the reverse of the remaining suffix to the front
        return rev.substring(0, s.length() - longestPrefix) + s;
    }
}

