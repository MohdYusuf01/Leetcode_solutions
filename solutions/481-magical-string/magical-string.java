class Solution {
    public int magicalString(int n) {
        if (n <= 3) {
            return n == 1 ? 1 : 1;
        }

        int[] arr = new int[n];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 2;

        int count = 1;
        int i = 2;
        int j = 3;
        int num = 1;

        while (j < n) {
            int repeat = arr[i];

            for (int k = 0; k < repeat && j < n; k++) {
                arr[j] = num;

                if (num == 1) {
                    count++;
                }

                j++;
            }

            num = 3 - num;
            i++;
        }

        return count;
    }
}