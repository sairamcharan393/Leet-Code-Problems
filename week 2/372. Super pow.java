lass Solution {
    public int superPow(int a, int[] b)
    {
         int mod = 1337;
        a %= mod;
        int result = 1;
        for (int digit : b) {
            int p10 = 1;
            for (int i = 0; i < 10; i++) {
                p10 = (p10 * result) % mod;
            }
            int pd = 1;
            for (int i = 0; i < digit; i++) {
                pd = (pd * a) % mod;
            }
            result = (p10 * pd) % mod;
        }
        return result;
    }
}
