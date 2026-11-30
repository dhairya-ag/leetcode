class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] word = sentence.split(" ");
        for(int i = 0; i < word.length; i++){
            if (word[i].length() > 1 && word[i].charAt(0) == '$') {
                try {
                    long num = Long.parseLong(word[i].substring(1));
                    double price = num * (100 - discount) / 100.0;
                    word[i] = "$" + String.format("%.2f", price);
                } catch (NumberFormatException e) {
                }
            }
        }
        return String.join(" ", word);
    }
}