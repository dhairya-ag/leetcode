class Solution {
    public boolean canCross(int[] stones) {
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
        for(int stone : stones){
            map.put(stone, new HashSet<>());
        }
        map.get(stones[0]).add(1);
        for(int stone : stones){
            HashSet<Integer> set = map.get(stone);
            for(int jump : set){
                int pos = jump + stone;
                if(pos == stones[stones.length - 1]) return true;
                if(map.containsKey(pos)){
                    if(jump - 1 > 0) map.get(pos).add(jump - 1);
                    map.get(pos).add(jump);
                    map.get(pos).add(jump + 1);
                }
            } 
        }
        return false;
    }
}