class Solution {
    public int[] leftRightDifference(int[] nums) {
int [] ans = Answer(nums);
return ans;
    }
 public static int [] Answer(int [] arr) {
		int n = arr.length;
		int [] left = new int[n];
		int [] right = new int [n];
		
		for(int i = 1; i<n; i++) {
			left[i] = left[i-1] + arr[i-1];
		}
		
		for(int i = n-2; i>=0; i--) {
			right[i] = right[i+1] + arr[i+1];
		}
		
		for(int i = 0; i<n; i++) {
			arr[i] = Math.abs(left[i] - right[i]);
		}
		
		return arr;
		
	}
}

