class Solution {
    public boolean isAnagram(String s, String t) {
       int l1= s.length();
       int l2= t.length();
       int freq[]=new int[26];
      if(l1!=l2)
      return false;
      else
      {
       for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
      }
    }
}