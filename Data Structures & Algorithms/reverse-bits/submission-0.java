class Solution {
    public int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            result <<= 1;       // make room on the right
            result |= n & 1;    // copy n's last bit
            n >>>= 1;           // remove that bit from n
        }
        return result;
    }
}