class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Long> pq = new PriorityQueue<>(Collections.reverseOrder());

        long sum = 0;

        for (int num : target) {
            pq.offer((long) num);
            sum += num;
        }

        while (true) {
            long max = pq.poll();
            long rest = sum - max;

            if (max == 1 || rest == 1) {
                return true;
            }

            if (rest == 0 || max <= rest) {
                return false;
            }

            long prev = max % rest;

            if (prev == 0) {
                return false;
            }

            sum = rest + prev;
            pq.offer(prev);
        }
    }
}

