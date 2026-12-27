class Solution {
    public long countSubarrays(int[] nums) {
        long ans = 0;
        List<long[]> prev = new ArrayList<>();

        for(int x : nums){
            List<long[]> curr = new ArrayList<>();
            curr.add(new long[]{x, x, 1});

            for(long[] p : prev){
                int and = (int) p[0] & x;
                int gcd = gcd((int) p[1], x);

                int last = curr.size() - 1;

                if(curr.get(last)[0] == and && curr.get(last)[1] == gcd){
                    curr.get(last)[2] += p[2];
                }
                else{
                    curr.add(new long[]{and, gcd, p[2]});
                }
            }

            for(long[] p : curr){
                if(p[0] == p[1]){
                    ans += p[2];
                }
            }
            prev = curr;
        }
        return ans;
    }

    private int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
