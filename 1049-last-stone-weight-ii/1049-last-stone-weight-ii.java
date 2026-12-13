class Solution {
    int[][] dp;
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        for (int stone : stones) {
            sum += stone;
        }
        int target = sum / 2;
        dp = new int[stones.length][target + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        int s1 = helper(stones, stones.length - 1, target);
        return sum - 2 * s1;
    }
    private int helper(int[] stones, int i, int target) {
        if (i < 0 || target == 0) {
            return 0;
        }
        if (dp[i][target] != -1) {
            return dp[i][target];
        }
        int notTake = helper(stones, i - 1, target);
        int take = 0;
        if (stones[i] <= target) {
            take = stones[i] + helper(stones, i - 1, target - stones[i]);
        }
        return dp[i][target] = Math.max(take, notTake);
    }
}