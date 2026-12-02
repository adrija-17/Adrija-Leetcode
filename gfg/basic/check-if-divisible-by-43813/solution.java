class Solution {
    boolean divisibleBy4(String s) {
        int n = s.length();
        String last = n >= 2 ? s.substring(n - 2) : s;
        return Integer.parseInt(last) % 4 == 0;
    }
}