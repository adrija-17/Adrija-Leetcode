class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase();
        String st="";
        for(int i=0; i<s.length(); i++)
        {
         if(Character.isLetterOrDigit(s.charAt(i)))
         st=st+s.charAt(i);
        }
        String rev = "";
          for (int i = st.length() - 1; i >= 0; i--)
           {
           rev = rev + st.charAt(i);
           }
           return rev.equals(st);
    }
}