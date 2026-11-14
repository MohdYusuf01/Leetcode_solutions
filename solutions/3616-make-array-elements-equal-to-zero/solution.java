
class Solution {
    public int countValidSelections(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            if (nums[i] != 0) {
                continue;
            }

            for (int dir : new int[]{-1, 1}) {

                int[] arr = nums.clone();
                int curr = i;
                int direction = dir;

                while (curr >= 0 && curr < n) {

                    if (arr[curr] == 0) {
                        curr += direction;
                    } else {
                        arr[curr]--;
                        direction = -direction;
                        curr += direction;
                    }
                }

                boolean valid = true;

                for (int num : arr) {
                    if (num != 0) {
                        valid = false;
                        break;
                    }
                }

                if (valid) {
                    ans++;
                }
            }
        }

        return ans;
    }
}

