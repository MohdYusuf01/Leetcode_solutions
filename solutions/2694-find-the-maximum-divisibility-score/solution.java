
class Solution {
    public int maxDivScore(int[] nums, int[] divisors) {

        int maxScore = -1;
        int answer = Integer.MAX_VALUE;

        for (int d : divisors) {

            int score = 0;

            for (int num : nums) {
                if (num % d == 0) {
                    score++;
                }
            }

            if (score > maxScore) {
                maxScore = score;
                answer = d;
            } 
            else if (score == maxScore && d < answer) {
                answer = d;
            }
        }

        return answer;
    }
}

