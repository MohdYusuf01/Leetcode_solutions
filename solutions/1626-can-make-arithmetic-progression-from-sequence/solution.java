class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        Arrays.sort(arr);
       return Check_sequence(arr); 
    }
    public static boolean Check_sequence(int [] arr) {
		int diff = arr[1]-arr[0];
		for(int i = 2; i<arr.length; i++) {
			if(arr[i]-arr[i-1]!=diff) {
				return false;
			}
		}
		return true;
	}
	
}

