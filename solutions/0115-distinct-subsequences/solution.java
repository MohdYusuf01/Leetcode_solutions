class Solution {
    public int numDistinct(String s, String t) {
        int dp[][] = new int[s.length()][t.length()];
        for (int[] a : dp)
            Arrays.fill(a, -1);
        return Coin(s,t, 0,0, dp);
        
    }
    public static int Coin(String s, String t, int i,int j, int dp[][]) { // s===coin and t===amt in coin change 2 with finite supply
		if (j==t.length())
			return 1;

		if (i == s.length())
			return 0;

		if (dp[i][j] != -1)
			return dp[i][j];

		int inc = 0;
		int exc = 0;
		if (s.charAt(i)== t.charAt(j)) {
			inc = Coin(s,t,i+1,j+1, dp);
		}
		exc = Coin(s,t, i + 1,j, dp);
		return dp[i][j] = inc + exc;
	}
}
