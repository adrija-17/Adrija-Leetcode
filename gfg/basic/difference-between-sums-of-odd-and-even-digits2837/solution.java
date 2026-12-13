class Solution {
    public boolean checkDigitSums(String s) {
        int e = 0, o = 0;
        for (int i = 0; i < s.length(); i++)
        {
            int d = s.charAt(i) - '0';
            if (i % 2 == 0)
            e += d;
            else 
            o += d;
        }
        return e == o;
    }
}