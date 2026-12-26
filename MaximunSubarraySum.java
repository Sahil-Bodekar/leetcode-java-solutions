class Solution {
    public int maxSubArray(int[] nums) {
        int cs = 0;
        int maxSum = Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++) {
            cs = cs + nums[i];
            maxSum = Math.max(cs, maxSum);
            if(cs < 0) {
                cs = 0;
            }
            
        }
        return maxSum;
    }
}

//note 
// Kadane's me yaad rakho ki har step pe do choice hoti hain: purane subarray ko aage badhao ya yahin se naya shuru karo.
// - Time Complexity: O(n) – Array ko sirf ek baar traverse karte hain.
// - Space Complexity: O(1) – Extra array use nahi hota.