class Solution {
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double total = 0.0;

        for(int i = 0; i<n; i++){
            int maxVal = nums[i];
            int minVal = nums[i];
            for(int j = i; j<n; j++){
                if(nums[j]>maxVal){
                    maxVal = nums[j];
                    
                }
                if(nums[j]<minVal){
                    minVal = nums[j];
                }
                total += (double) maxVal/minVal;
            }
        }
        return total;
    }
}
