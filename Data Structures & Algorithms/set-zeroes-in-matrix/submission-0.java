class Solution {
    public void setZeroes(int[][] matrix) {
        int n = matrix.length;        // rows
        int m = matrix[0].length;     // columns

        boolean firstRow = false, firstCol = false;

        // 1. Does the first row or column already contain a 0?
        for (int j = 0; j < m; j++) {
            if (matrix[0][j] == 0) firstRow = true;
        }
        for (int i = 0; i < n; i++) {
            if (matrix[i][0] == 0) firstCol = true;
        }

        // 2. Mark rows and columns
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // 3. Zero the inner cells using the marks
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        // 4. Handle the first row and column last
        if (firstRow) {
            for (int j = 0; j < m; j++) matrix[0][j] = 0;
        }
        if (firstCol) {
            for (int i = 0; i < n; i++) matrix[i][0] = 0;
        }
    }
}