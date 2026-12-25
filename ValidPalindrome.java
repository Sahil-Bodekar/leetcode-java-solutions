class Solution {
    public boolean isPalindrome(String s) {
        String newStr = removeAllAlphaNumeric(s);

        for(int i=0; i<newStr.length()/2; i++) {
            if(newStr.charAt(i) != newStr.charAt(newStr.length() - 1 - i) ) {
                return false;
            }
        }
        return true;
    }

    public String removeAllAlphaNumeric(String s) {
        String newStr = s.replaceAll("[^A-Za-z0-9]", "");
        return newStr.toLowerCase();
    }
}