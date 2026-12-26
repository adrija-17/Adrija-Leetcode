class Solution {
    static boolean isPowerOf3(int n) {
        int c=0;
        for(int i=0; i<=20; i++)
        {
            if(n==(long)Math.pow(3,i))
            {
                c=1;
                break;
            }
        }
        if(c==1)
        return true;
        else
        return false;
    }
}