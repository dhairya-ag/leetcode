class Solution {
    int[][] dp;
    public boolean predictTheWinner(int[] nums) {
        dp = new int[nums.length + 1][nums.length + 1];
        for(int[] x: dp) Arrays.fill(x, -1);
        return helper(nums, 0, nums.length - 1) >= 0;
    }
    private int helper(int[] nums, int i, int j){
        if(i == j) return nums[i];
        if(dp[i][j] != -1) return dp[i][j];
        int first = nums[i] - helper(nums, i + 1, j);
        int last = nums[j] - helper(nums, i, j - 1);
        return dp[i][j] = Math.max(first, last);
    }
}