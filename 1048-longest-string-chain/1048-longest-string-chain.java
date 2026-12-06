class Solution {
    public int longestStrChain(String[] words) {
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        int n = words.length;
        int[][] dp = new int[n][n + 1];
        for(int i = 0; i < n; i++) Arrays.fill(dp[i], -1);
        return helper(words, 0, -1, dp);
    }
    private int helper(String[] words, int i, int prev, int[][] dp){
        if(i == words.length) return 0;
        if(dp[i][prev + 1] != -1) return dp[i][prev + 1];
        int skip = helper(words, i + 1, prev, dp);
        int take = 0;
        if(prev == -1 || isPredecessor(words[prev], words[i])){
            take = 1 + helper(words, i + 1, i, dp);
        }
        return dp[i][prev + 1] = Math.max(skip, take);
    }
    private boolean isPredecessor(String first, String second){
        if(first.length() != second.length() - 1) return false;
        int i = 0;
        int j = 0;
        while(i < first.length() && j < second.length()){
            if(first.charAt(i) ==  second.charAt(j)){
                i++;
                j++;
            } else j++;
        }
        return i == first.length();
    }
}