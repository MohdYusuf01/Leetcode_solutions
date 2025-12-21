class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        return Circular_Sum(nums);
    }

    public static int Circular_Sum(int [] arr) {
		int Linearsum = Kadanes_Algorithm(arr);
		int total_sum = 0;
		for(int i = 0; i<arr.length; i++) {
			total_sum += arr[i];
			arr[i] = arr[i]*-1;
		}
		int middle_sum = Kadanes_Algorithm(arr);
		int circular_sum = total_sum+middle_sum;
		if(circular_sum==0) {
			return Linearsum;
		}
		return Math.max(circular_sum,  Linearsum);
		
	}

	
	
	public static int Kadanes_Algorithm(int[] arr) {
		int ans = Integer.MIN_VALUE;
		int currsum = 0;
		for (int i = 0; i < arr.length; i++) {
			currsum += arr[i];
			ans = Math.max(ans, currsum); 
			if(currsum<0) {
				currsum=0;
			}

		}
		return ans;

	}
}

