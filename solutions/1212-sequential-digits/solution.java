class Solution {
    public List<Integer> sequentialDigits(int low, int high) {

        return digits(low, high);
    }

    public static List<Integer> digits(int low, int high) {
        List<Integer> ll = new ArrayList<>();

        String s = "123456789";

        for (int len = 2; len <= 9; len++) {
            for (int i = 0; i + len <= 9; i++) {
                int num = Integer.parseInt(s.substring(i, i + len));

                if (num >= low && num <= high) {
                    ll.add(num);
                }
            }
        }

        Collections.sort(ll);

        return ll;
    }

}

