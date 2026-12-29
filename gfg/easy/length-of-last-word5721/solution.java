class Solution {
    public int lastWordLen(String s) {
        // code here
        s=s.trim();
        int p=s.lastIndexOf(" ");
        int c=0;
        for(int i=p+1; i<s.length(); i++)
        {
            c++;
        }
        return c;
    }
}