import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++) {
            if(set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}

//note
// A HashSet in Java is a collection class in the java.util package that stores unique elements in no guaranteed order, backed internally by a HashMap.

// Characteristics

// • No duplicates. Adding an element that already exists in the set is ignored and returns false.

// • Unordered. Elements are stored based on their hash codes, so iteration order is unpredictable and can change over time.

// • Fast performance. Basic operations (add, remove, contains, and size) run in O(1) average time complexity.