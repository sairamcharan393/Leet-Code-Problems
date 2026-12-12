class Solution {
    public int divide(int dividend, int divisor)
    {
        
      if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean isNegative = (dividend < 0) ^ (divisor < 0);
        long absDividend = Math.abs((long) dividend);
        long absDivisor = Math.abs((long) divisor);

        int quotient = 0;

        for (int i = 31; i >= 0; i--) {
            if ((absDividend >> i) >= absDivisor) {
                absDividend -= (absDivisor << i);
                quotient += (1 << i);
            }
        }

        return isNegative ? -quotient : quotient;
    }
}
