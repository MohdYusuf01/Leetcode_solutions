class Solution {
    public List<Integer> getRow(int rowIndex) {
        return Pascal(rowIndex);
    }

    public List<Integer> Pascal(int n) {
        List<Integer> ll = new ArrayList<>();
        long value = 1;

        for (int c = 0; c <= n; c++) {
            ll.add((int) value);
            value = value * (n - c) / (c + 1);
        }

        return ll;
    }
}

