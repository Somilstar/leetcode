class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {                 // b holds the carries still to be added
            int carry = (a & b) << 1;    // where both bits are 1, carry into the next column
            a = a ^ b;                   // add without the carries
            b = carry;                   // now add the carries in the next round
        }
        return a;
    }
}