class Solution {
    public int monkeyMove(int n)
    {
         long mod = 1000000007L;
        long result = 1L;
        long base = 2L;
        long exp = n;

        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                result = (result * base) % mod;
            }
