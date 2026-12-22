class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int val : map.values()){
            pq.add(val);
            if(pq.size() > k){
                pq.poll();
            }
        }
        int ans = 0;
        for(int val : pq){
            ans += val;
        }
        return s.length() - ans;
    }
}