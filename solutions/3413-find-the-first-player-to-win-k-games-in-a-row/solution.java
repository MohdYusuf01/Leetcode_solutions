class Solution {
    public int findWinningPlayer(int[] skills, int k) {
           int winner = 0;
        int count = 0;

        for (int i = 1; i < skills.length; i++) {

            if (skills[winner] > skills[i]) {
                count++;
            } else {
                winner = i;
                count = 1;
            }

            if (count == k) {
                return winner;
            }
        }

        return winner;
    }
}

