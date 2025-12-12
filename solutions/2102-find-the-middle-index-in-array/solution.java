class Solution {
    public int findMiddleIndex(int[] nums) {
    int ans = Middle(nums);
    return ans;
	}

	public static int Middle(int [] arr) {
	int n = arr.length;
	int [] left = new int [n];
	int [] right = new int [n];
	
	for(int i = 1; i<n; i++) {
		left[i] = left[i-1] + arr[i-1];
	}
	
	for(int i = n-2; i>=0; i--) {
		right[i] = right[i+1] + arr[i+1];
	}
	
	for(int i = 0; i<n; i++) {
		
			if(left[i]==right[i]) {
				return i;
			}
		
	}
	return -1;
	
	}
	
}
