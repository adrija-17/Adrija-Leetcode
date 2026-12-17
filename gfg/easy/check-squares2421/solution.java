class Solution {
    public boolean checkSquares(int n)
    {
        for (int a = 0; (long) a * a <= n; a++) 
        {
            int rest = n - a * a;
            int b = (int) Math.sqrt(rest);
            if (b * b == rest) 
            return true;
        }
        return false;
    }
}