class Solution {
    public int[] colSum(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        int[] res = new int[cols];

        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += mat[i][j];
            }
            res[j] = sum;
        }
        return res;
    }
}