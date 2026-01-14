class Solution {
    public int divide(int dividend, int divisor) {
        return (Divide(dividend,divisor));
    }

    public static int Divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
		int rem = dividend/divisor;
		return rem;
	}
	
}

