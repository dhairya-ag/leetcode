class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        int[] result = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i=0; i < n; i++){
            result[0] = i;
            int compliment = target - nums[i];
            if (map.containsKey(compliment)){
                result[1] = map.get(compliment);
                return result;
            } 
            map.put(nums[i],i);
        }
        return result;
    }
}