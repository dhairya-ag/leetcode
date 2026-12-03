class Solution {
    public boolean detectCapitalUse(String word) {
        if(word.length() == 1) return true;
        if(Character.isLowerCase(word.charAt(0))){
            for(char c : word.toCharArray()){
                if(Character.isUpperCase(c)) return false;
            }
        }
        if(Character.isUpperCase(word.charAt(0))){
            if(Character.isLowerCase(word.charAt(1))){
                for(int i = 2; i < word.length(); i++){
                    if(Character.isUpperCase(word.charAt(i))){
                        return false;
                    }
                }
            }
            if(Character.isUpperCase(word.charAt(1))){
                for(int i = 2; i < word.length(); i++){
                    if(Character.isLowerCase(word.charAt(i))){
                        return false;
                    }
                }
            }
        }
        return true;
    }
}