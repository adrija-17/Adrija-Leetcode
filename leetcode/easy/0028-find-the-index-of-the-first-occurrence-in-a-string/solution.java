class Solution {
    public int strStr(String haystack, String needle) {
        int n1=haystack.length();
        int n2=needle.length();
        for(int i=0; i+n2<=n1; i++)
        {
             String st = haystack.substring(i, i + n2);
            if(st.equals(needle))
            return i;
        }
        
        return -1;
    }
}