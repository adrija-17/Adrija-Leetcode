class Solution {
    public String convert(String s) {
        String res = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (i == 0 || s.charAt(i - 1) == ' ') {
                res = res + Character.toUpperCase(c);   
            } else {
                res = res + c;                          
            }
        }
        return res;
    }
}