class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int expected = n * (n + 1) / 2;  // sum of 0..n

        for (int num : nums) {
            expected -= num;
        }
        return expected;
    }
}