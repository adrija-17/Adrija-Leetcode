class Solution {
    String merge(String s1, String s2) {
     int l= s1.length()+s2.length();
     char c1,c2;
     String s="";
    for (int i=0; i<l;i++)
     {
         if(i<s1.length())
         {
           c1= s1.charAt(i);
           s=s+c1;
         }
          if(i<s2.length())
          {
            c2= s2.charAt(i);
            s=s+c2;
          }
    }
    return s;
    }
}