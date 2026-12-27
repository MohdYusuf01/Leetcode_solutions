class Solution {

    static class State {
        int and, gcd, lo, hi;

        State(int a, int g, int l, int h) {
            and = a;
            gcd = g;
            lo = l;
            hi = h;
        }
    }

    static class Fenwick {
        long[] bit;
        int n;

        Fenwick(int n) {
            this.n = n;
            bit = new long[n + 2];
        }

        void add(int i, long val) {
            for (; i <= n; i += i & -i) {
                bit[i] += val;
            }
        }

        void rangeAdd(int l, int r, long val) {
            if (l > r) return;

            add(l + 1, val);

            if (r + 1 < n) {
                add(r + 2, -val);
            }
        }

        long query(int i) {
            long sum = 0;

            for (i++; i > 0; i -= i & -i) {
                sum += bit[i];
            }

            return sum;
        }
    }

    public long[] countSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;
        int q = queries.length;

        long[] ans = new long[q];

        Fenwick slope = new Fenwick(n);
        Fenwick constant = new Fenwick(n);

        Integer[] order = new Integer[q];

        for (int i = 0; i < q; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) ->
            Integer.compare(queries[a][1], queries[b][1])
        );

        List<State> prev = new ArrayList<>();

        int ptr = 0;

        for (int i = 0; i < n; i++) {

            int x = nums[i];

            List<State> curr = new ArrayList<>();

            curr.add(new State(x, x, i, i));

            for (State p : prev) {

                int a = p.and & x;
                int g = gcd(p.gcd, x);

                State last = curr.get(curr.size() - 1);

                if (last.and == a && last.gcd == g) {
                    last.lo = p.lo;
                } else {
                    curr.add(new State(a, g, p.lo, p.hi));
                }
            }

            for (State s : curr) {

                if (s.and == s.gcd) {

                    int l = s.lo;
                    int r = s.hi;

                    constant.rangeAdd(
                        0, l, r - l + 1
                    );

                    if (l + 1 <= r) {
                        slope.rangeAdd(l + 1, r, -1);

                        constant.rangeAdd(
                            l + 1, r, r + 1
                        );
                    }
                }
            }

            prev = curr;

            while (ptr < q &&
                   queries[order[ptr]][1] == i) {

                int id = order[ptr];
                int l = queries[id][0];

                ans[id] = slope.query(l) * l
                        + constant.query(l);

                ptr++;
            }
        }

        return ans;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

