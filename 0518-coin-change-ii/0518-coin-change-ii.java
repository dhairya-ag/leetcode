import java.util.*;

class Solution {
    int[][] dp;
    public int change(int amount, int[] coins) {
        int n = coins.length;
        dp = new int[n][amount + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return helper(coins, n - 1, amount);
    }
    private int helper(int[] coins, int i, int amount) {
        if (amount == 0) return 1;
        if (i < 0 || amount < 0) return 0;
        if (dp[i][amount] != -1) {
            return dp[i][amount];
        }
        int take = helper(coins, i, amount - coins[i]);
        int notTake = helper(coins, i - 1, amount);
        return dp[i][amount] = take + notTake;
    }
}