class Solution {
    public int countSubarrays(int[] nums) {
        Set<Integer> see = new HashSet<>();
        int validCount = 0;

        for(int value: nums){
            if(!see.add(value)){
                validCount++;
            }
        }
        return validCount;
    }
}
