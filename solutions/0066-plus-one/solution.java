class Solution {
    public int[] plusOne(int[] digits) {
        int[] nums = { 1 };
        return Sum_of_two_array(digits, nums);
    }

    public static int[] Sum_of_two_array(int[] arr1, int[] arr2) {
        ArrayList<Integer> ll = new ArrayList<>();
        int i = arr1.length - 1, j = arr2.length - 1;
        int carry = 0;
        while (i >= 0 && j >= 0) {
            int sum = carry + arr1[i] + arr2[j];
            ll.add(sum % 10);
            carry = sum / 10;
            i--;
            j--;

        }
        while (i >= 0) {
            int sum = carry + arr1[i];
            ll.add(sum % 10);
            carry = sum / 10;
            i--;
        }
        while (j >= 0) {
            int sum = carry + arr2[j];
            ll.add(sum % 10);
            carry = sum / 10;
            j--;
        }
        if (carry != 0) {
            ll.add(carry);
        }
        int[] ans = new int[ll.size()];
        int idx = 0;
        for (int k = ll.size() - 1; k >= 0; k--) {
            ans[idx++] = ll.get(k);
        }
        return ans;

    }

}
