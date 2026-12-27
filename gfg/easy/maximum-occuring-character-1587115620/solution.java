class Solution {
    public char maxOccurringChar(String s) {
      
          char best='a';
          int max=0;
          for(char ch='a';ch<='z';ch++)
          {
              int c=0;
              for(int i=0; i<s.length();i++)
              {
                  if(s.charAt(i)==ch)
                  c++;
              }
              if(c>max)
              {
                  max=c;
                  best=ch;
              }
          }
          return best;
      }
}