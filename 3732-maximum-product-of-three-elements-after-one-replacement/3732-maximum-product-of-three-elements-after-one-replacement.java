class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        long first = nums[n - 1];
        long second = nums[n - 2];
        long third = nums[0];
        long fourth = nums[1];
        long ans1 = first * second * 100000;
        long ans2 = third * fourth * 100000;
        long ans3 = first * third * (-100000);
        return Math.max(ans1, Math.max(ans2, ans3));
    }
}