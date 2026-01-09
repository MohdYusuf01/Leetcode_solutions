class Solution {
    public int smallestRepunitDivByK(int k) {
        return IsDivisible(k);
    }


    public static int IsDivisible(int k) {
		if(k%2==0 || k%5==0) {
			return -1;
		}
		else {
			
			int rem = 0;
			for(int i = 1; i<=k; i++) {
				rem = (rem*10+1)%k;
				if(rem%k==0) {
					return i;
				}
			}
			return -1;
			
		}
	}
}
