class Solution {
    public int firstMissingPositive(int[] nums) {
        int max = Integer.MIN_VALUE;
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            if(num > 0){
                set.add(num);
                max = Math.max(max, num);
            }
        }
        if(set.isEmpty()) return 1;
        for(int i = 1; i <= max; i++){
            if(!set.contains(i))  return i;
        }
        return max + 1;
    }
}