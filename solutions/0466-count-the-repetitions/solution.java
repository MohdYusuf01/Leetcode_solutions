
class Solution {
    public int getMaxRepetitions(String s1, int n1, String s2, int n2) {

        int s1Len = s1.length();
        int s2Len = s2.length();

        int[] repeatCount = new int[n1 + 1];
        int[] nextIndex = new int[n1 + 1];

        int j = 0;
        int count = 0;

        for (int i = 1; i <= n1; i++) {

            for (int k = 0; k < s1Len; k++) {
                if (s1.charAt(k) == s2.charAt(j)) {
                    j++;

                    if (j == s2Len) {
                        j = 0;
                        count++;
                    }
                }
            }

            repeatCount[i] = count;
            nextIndex[i] = j;

            for (int k = 0; k < i; k++) {
                if (nextIndex[k] == j) {

                    int preCount = repeatCount[k];
                    int inLoopCount = repeatCount[i] - repeatCount[k];

                    int remaining = n1 - k;
                    int loopLength = i - k;

                    int totalCount = preCount;

                    totalCount += (remaining / loopLength) * inLoopCount;

                    totalCount += repeatCount[k + (remaining % loopLength)] - preCount;

                    return totalCount / n2;
                }
            }
        }

        return repeatCount[n1] / n2;
    }
}

