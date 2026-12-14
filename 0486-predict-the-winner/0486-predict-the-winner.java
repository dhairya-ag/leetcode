class Solution {
    public boolean predictTheWinner(int[] nums) {
        return helper(nums, 0, nums.length - 1) >= 0;
    }
    private int helper(int[] nums, int i, int j){
        if(i == j) return nums[i];
        int first = nums[i] - helper(nums, i + 1, j);
        int last = nums[j] - helper(nums, i, j - 1);
        return Math.max(first, last);
    }
}