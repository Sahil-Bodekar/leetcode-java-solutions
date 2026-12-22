import java.util.Arrays;

class Solution {
    public boolean isAnagram(String s, String t) {
        
        if(s.length() != t.length()) {
            return false;
        }

        char[] arr1 = s.toCharArray(); //convert s string into character arr
        char[] arr2 = t.toCharArray();

        Arrays.sort(arr1); 
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2); //Arrays.equals(x, y) in Java returns a boolean—true if both arrays have the same length and matching elements in the same order, and false otherwise
    }
}

// Problem: Two Sum
// Platform: LeetCode
// Approach: HashMap
// Time Complexity: O(n)
// Space Complexity: O(n)