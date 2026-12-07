class Solution {
    public int[] findSum(int n) {
        int a[]= new int[2];
        int e=0,o=0;
        for(int i=0; i<=n; i++)
        {
            if(i%2!=0)
            o+=i;
            else
            e+=i;
        }
        a[0]=o;
        a[1]=e;
        return a;
    }
}