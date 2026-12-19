class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        for(int i = 0; i < words.length; i++){
            if(n == 0) break;
            if(words[i].length() > n) return false;
            n -= words[i].length();
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < words.length; i++){
            sb.append(words[i]);
        }
        int i = 0;
        while(i < s.length() && i < sb.length()){
            if(s.charAt(i) != sb.charAt(i)) return false;
            i++;
        }
        return i == s.length();
    }
}