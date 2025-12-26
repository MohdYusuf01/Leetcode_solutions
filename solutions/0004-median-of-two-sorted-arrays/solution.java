class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return Median(nums1, nums2);
    }

    public static double Median(int [] arr1, int [] arr2) {
		int n = arr1.length, m = arr2.length;
		int [] ans = new int[n+m];
		for(int i = 0; i<n; i++) {
			ans[i] = arr1[i];
		}
		for(int i = 0; i<m; i++) {
			ans[n+i] = arr2[i];
		}
	Arrays.sort(ans);
		
	int len = ans.length;
		double median;
		if(len%2==0) {
			 median = (ans[len/2-1] + ans[len/2])/2.0;
		}
		else {
			median = ans[len/2];
		}
		return median;
	}

}
