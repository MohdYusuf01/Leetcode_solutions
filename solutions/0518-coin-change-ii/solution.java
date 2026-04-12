class Solution {
    public int change(int amount, int[] coins) {
       
       
       int[][] dp = new int[coins.length][amount+1];
		for(int[] a: dp) {
			Arrays.fill(a, -1);
		}
		
		return Coin_Change(amount, coins, 0, dp);
		
	}
	
	public static int Coin_Change(int amount, int[] arr, int i, int[][] dp) {
		
		if(amount==0){
			return 1;
		}
		if(i==arr.length) {
			return 0;
		}
		if(dp[i][amount]!=-1) {
			return dp[i][amount];
		}
		
		int inc = 0, exc = 0;
		if(amount>= arr[i]) {
			inc = Coin_Change(amount - arr[i], arr, i, dp);
		}
		exc = Coin_Change(amount, arr, i+1, dp);

		return dp[i][amount] = exc + inc;
		
		
	}

}
