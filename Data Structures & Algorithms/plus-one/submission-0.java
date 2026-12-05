class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;  // 9 becomes 0, carry continues
        }

        // reached only if every digit was 9
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }
}