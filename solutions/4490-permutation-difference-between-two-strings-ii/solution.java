class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        int[] freq = new int[26];

        for(int i = 0; i<n; i++){
            freq[s.charAt(i) - 'a']++;
        }

        int[][] pos = new int[26][];
        for(int i = 0; i<26; i++){
            pos[i] = new int[freq[i]];
        }

        int[] idx = new int[26];

        for(int i = 0; i<n; i++){
            int c = s.charAt(i) - 'a';
            pos[c][idx[c]++] = i;
        }

        long ans = 0;
         int[] seen = new int[26];

        for(int i = 0; i<n; i++){
            int c = t.charAt(i) - 'a';
            int j = pos[c][seen[c]++];
            ans += Math.abs(i-j);
        }

        return ans;
    }
}
