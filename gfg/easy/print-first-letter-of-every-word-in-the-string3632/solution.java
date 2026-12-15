class Solution {
    String firstAlphabet(String s) {
        // code here
        String st="";
        s=" "+s;
       for (int i = 0; i < s.length() - 1; i++)
       {
        if (s.charAt(i) == ' ' && s.charAt(i + 1) != ' ') 
        {
          st += s.charAt(i + 1);
         }
        }
      return st;
    }
}