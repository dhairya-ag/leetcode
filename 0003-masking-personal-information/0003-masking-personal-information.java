class Solution {
    public String maskPII(String s) {
        if (s.contains("@")) {
        String[] parts = s.toLowerCase().split("@");
        return parts[0].charAt(0) + "*****" + parts[0].charAt(parts[0].length() - 1) + "@" + parts[1];
        }
        String digits = s.replaceAll("[^0-9]", "");
        int countryDigits = digits.length() - 10;
        return (countryDigits == 0 ? "" : "+" + "*".repeat(countryDigits) + "-") + "***-***-"+ digits.substring(digits.length() - 4);
    }
}