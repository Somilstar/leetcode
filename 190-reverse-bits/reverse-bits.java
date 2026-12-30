public class Solution {
    public int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            result = (result << 1) | (n & 1);   // make room, then add n's last bit
            n >>>= 1;                           // move to n's next bit
        }
        return result;
    }
}