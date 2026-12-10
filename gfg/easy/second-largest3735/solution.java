class Solution {
    public int getSecondLargest(int[] arr) {
        int first = -1, second = -1;   

        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            if (x > first) {
                second = first;        
                first = x;
            } else if (x < first && x > second) {
                second = x;
            }
        }
        return second;
    }
}