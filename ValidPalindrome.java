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

    // Approach 1: Clean string using Regex + Two Pointers
    // Time Complexity: O(n) | Space Complexity: O(n)

    public boolean isPalindrome2(String s) {
        String newStr = removeAllAlphaNumeric(s);
        Integer left = 0;
        Integer right = newStr.length()-1;

        while(left < right) {
            if(newStr.charAt(left) != newStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public String removeAllAlphaNumeric2(String s) {
        String newStr = s.replaceAll("[^A-Za-z0-9]", "");
        return newStr.toLowerCase();
    }
}


