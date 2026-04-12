class Solution {
    public int minCostClimbingStairs(int[] cost) {
     int [] dp = new int[cost.length];
Arrays.fill(dp, -1);
int zero = Min_Cost(cost, 0, dp);
int one = Min_Cost(cost, 1, dp);
int ans = Math.min(zero,one);

return ans;
	}
	
	public static int Min_Cost(int [] cost, int i, int [] dp) {
		
		if(i>=cost.length) {
			return 0;
		}
		if(dp[i]!=-1) {
			return dp[i];
		}
		
		int f1 = Min_Cost(cost, i+1, dp);
		int f2 = Min_Cost(cost, i+2, dp);
		return dp[i] = Math.min(f1, f2) + cost[i];
	}

}

