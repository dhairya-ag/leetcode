class Solution {
    public boolean isPossible(int[] target) {
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int num : target) {
            pq.add(num);
            sum += num;
        }
        while (true) {
            int max = pq.poll();
            long rest = sum - max;
            if (max == 1 || rest == 1) {
                return true;
            }
            if (rest == 0 || max <= rest) {
                return false;
            }
            int prev = (int)(max % rest);
            if (prev == 0) {
                return false;
            }
            sum = rest + prev;
            pq.add(prev);
        }
    }
}