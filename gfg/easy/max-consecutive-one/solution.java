class Solution {
    public int maxConsecBits(int[] arr) {
        // code here
        int max = 1, cur = 1;
        for (int i = 1; i < arr.length; i++)
        {
            if (arr[i] == arr[i - 1])
            cur++;
            else
            cur = 1;
            max = Math.max(max, cur);
        }
        return max;   
    }
}
