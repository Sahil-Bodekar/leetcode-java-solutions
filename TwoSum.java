import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            int curr = nums[i];
            int remainingSum = target - curr; 

            if(map.containsKey(remainingSum)) { //checks remaining sum exists int hashmap or not
                return new int[]{map.get(remainingSum), i};
            }

            map.put(curr, i);
        }
        return new int[]{};
    }
}

// Problem: Two Sum
// Platform: LeetCode
// Approach: HashMap
// Time Complexity: O(n)
// Space Complexity: O(n)