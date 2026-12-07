class Solution {
    public boolean isNarcissistic(int n) {
        int t=n;
        int s=0;
        int p = String.valueOf(n).length();
        while(t>0)
        {
            int d = t % 10;
             s = s + (int) Math.pow(d, p);
              t = t / 10;
        }
        if(s==n)
        return true;
        else
        return false;
    }
}