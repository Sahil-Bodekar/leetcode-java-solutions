class Solution {
    public void moveZeroes(int[] nums) {
        int i = 0;
        int j = 0;
        while( i < nums.length) {
            if(nums[i] != 0) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++; 
            }
            i++;
        } 
    }
}

// Two Pointer Approach kya hai?
// Isme hum 2 pointers use karte hain:
// - i (fast pointer): Array ke elements check karega.
// - j (slow pointer): Next non-zero element ki correct position track karega.