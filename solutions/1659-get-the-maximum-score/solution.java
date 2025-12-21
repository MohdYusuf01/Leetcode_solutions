class Solution {
    public int maxSum(int[] nums1, int[] nums2) {
        return Sum(nums1, nums2);
    }
    public static int Sum(int [] arr1, int [] arr2) {
        int mod=1000_000_007;
        long ans=0;
        int i=0;
        int j=0;
        int s1=0;
        int s2=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                i++;
            }
            else if(arr1[i]>arr2[j]){
                j++;
            }
            else{
                long sum1=sumofarray(arr1,s1,i);
                long sum2=sumofarray(arr2,s2,j);
                ans+=Math.max(sum1,sum2);
                s1=i+1;
                s2=j+1;
                i++;
                j++;
            }
        }
        long sum1=sumofarray(arr1,s1,arr1.length-1);
        long sum2=sumofarray(arr2,s2,arr2.length-1);
        ans+=Math.max(sum1,sum2);
        return (int)(ans%mod);
    }
    public static long sumofarray(int[]arr,int i,int j){
        long ans=0;
        for(;i<=j;i++){
            ans+=arr[i];
        }
        return ans;
    }
}
