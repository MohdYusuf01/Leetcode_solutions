class Solution {
    private static final class LongRangeTree {
        private final int n;
        private final long[] sum;
        private final long[] lazy;
        private final boolean[] hasLazy;

        LongRangeTree(int n) {
            this.n = n;
            this.sum = new long[4 * n + 4];
            this.lazy = new long[4 * n + 4];
            this.hasLazy = new boolean[4 * n + 4];
        }

        void assign(int ql, int qr, long val) {
            assign(1, 0, n - 1, ql, qr, val);
        }

        long query(int ql, int qr) {
            return query(1, 0, n - 1, ql, qr);
        }

        private void push(int node, int l, int r) {
            if (!hasLazy[node]) {
                return;
            }
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            apply(left, l, mid, lazy[node]);
            apply(right, mid + 1, r, lazy[node]);
            hasLazy[node] = false;
        }

        private void apply(int node, int l, int r, long val) {
            sum[node] = val * (r - l + 1);
            lazy[node] = val;
            hasLazy[node] = true;
        }

        private void assign(int node, int l, int r, int ql, int qr, long val) {
            if (ql <= l && r <= qr) {
                apply(node, l, r, val);
                return;
            }
            push(node, l, r);
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            if (ql <= mid) {
                assign(left, l, mid, ql, qr, val);
            }
            if (qr > mid) {
                assign(right, mid + 1, r, ql, qr, val);
            }
            sum[node] = sum[left] + sum[right];
        }

        private long query(int node, int l, int r, int ql, int qr) {
            if (ql <= l && r <= qr) {
                return sum[node];
            }
            push(node, l, r);
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            long total = 0;
            if (ql <= mid) {
                total += query(left, l, mid, ql, qr);
            }
            if (qr > mid) {
                total += query(right, mid + 1, r, ql, qr);
            }
            return total;
        }
    }

    private static final class DoubleRangeTree {
        private final int n;
        private final double[] sum;
        private final double[] lazy;
        private final boolean[] hasLazy;

        DoubleRangeTree(int n) {
            this.n = n;
            this.sum = new double[4 * n + 4];
            this.lazy = new double[4 * n + 4];
            this.hasLazy = new boolean[4 * n + 4];
        }

        void assign(int ql, int qr, double val) {
            assign(1, 0, n - 1, ql, qr, val);
        }

        double query(int ql, int qr) {
            return query(1, 0, n - 1, ql, qr);
        }

        private void push(int node, int l, int r) {
            if (!hasLazy[node]) {
                return;
            }
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            apply(left, l, mid, lazy[node]);
            apply(right, mid + 1, r, lazy[node]);
            hasLazy[node] = false;
        }

        private void apply(int node, int l, int r, double val) {
            sum[node] = val * (r - l + 1);
            lazy[node] = val;
            hasLazy[node] = true;
        }

        private void assign(int node, int l, int r, int ql, int qr, double val) {
            if (ql <= l && r <= qr) {
                apply(node, l, r, val);
                return;
            }
            push(node, l, r);
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            if (ql <= mid) {
                assign(left, l, mid, ql, qr, val);
            }
            if (qr > mid) {
                assign(right, mid + 1, r, ql, qr, val);
            }
            sum[node] = sum[left] + sum[right];
        }

        private double query(int node, int l, int r, int ql, int qr) {
            if (ql <= l && r <= qr) {
                return sum[node];
            }
            push(node, l, r);
            int mid = (l + r) >>> 1;
            int left = node << 1;
            int right = left | 1;
            double total = 0.0;
            if (ql <= mid) {
                total += query(left, l, mid, ql, qr);
            }
            if (qr > mid) {
                total += query(right, mid + 1, r, ql, qr);
            }
            return total;
        }
    }

    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        LongRangeTree maxTree = new LongRangeTree(n);
        DoubleRangeTree invMinTree = new DoubleRangeTree(n);

        Deque<int[]> maxStack = new ArrayDeque<>();
        Deque<int[]> minStack = new ArrayDeque<>();

        double curSum = 0.0;
        double total = 0.0;

        for (int r = 0; r < n; r++) {
            int val = nums[r];

            int maxStart = r;
            while (!maxStack.isEmpty() && nums[maxStack.peek()[2]] <= val) {
                int[] seg = maxStack.pop();
                long oldMax = nums[seg[2]];
                curSum -= oldMax * invMinTree.query(seg[0], seg[1]);
                maxStart = seg[0];
            }
            maxStack.push(new int[] { maxStart, r, r });
            maxTree.assign(maxStart, r, val);
            curSum += (long) val * invMinTree.query(maxStart, r);

            int minStart = r;
            while (!minStack.isEmpty() && nums[minStack.peek()[2]] >= val) {
                int[] seg = minStack.pop();
                double oldInvMin = 1.0 / nums[seg[2]];
                curSum -= maxTree.query(seg[0], seg[1]) * oldInvMin;
                minStart = seg[0];
            }
            minStack.push(new int[] { minStart, r, r });
            double invVal = 1.0 / val;
            invMinTree.assign(minStart, r, invVal);
            curSum += maxTree.query(minStart, r) * invVal;

            total += curSum;
        }

        return total;
    }
}
