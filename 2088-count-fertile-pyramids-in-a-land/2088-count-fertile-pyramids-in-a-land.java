class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        if (m < 2 || n < 3) return 0;

        int total = 0;
        int[] dp = new int[n];
        int[] nextDp = new int[n];

       System.arraycopy(grid[m - 1], 0, nextDp, 0, n);
        for (int r = m - 2; r >= 0; r--) {
            int[] row = grid[r];
            int[] belowRow = grid[r + 1];
            dp[0] = row[0];
            dp[n - 1] = row[n - 1];

            for (int c = 1; c < n - 1; c++) {
                if (row[c] == 1 && belowRow[c] == 1) {
                    int left = nextDp[c - 1];
                    int right = nextDp[c + 1];
                    int height = 1 + (left < right ? left : right);
                    dp[c] = height;
                    total += height - 1;
                } else {
                    dp[c] = row[c];
                }
            }
            int[] temp = nextDp;
            nextDp = dp;
            dp = temp;
        }

       System.arraycopy(grid[0], 0, nextDp, 0, n);
        for (int r = 1; r < m; r++) {
            int[] row = grid[r];
            int[] aboveRow = grid[r - 1];
            dp[0] = row[0];
            dp[n - 1] = row[n - 1];

            for (int c = 1; c < n - 1; c++) {
                if (row[c] == 1 && aboveRow[c] == 1) {
                    int left = nextDp[c - 1];
                    int right = nextDp[c + 1];
                    int height = 1 + (left < right ? left : right);
                    dp[c] = height;
                    total += height - 1;
                } else {
                    dp[c] = row[c];
                }
            }
            int[] temp = nextDp;
            nextDp = dp;
            dp = temp;
        }

        return total;
    }
}