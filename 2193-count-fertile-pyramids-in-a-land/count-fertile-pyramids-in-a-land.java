class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return count(grid, m, n, true) +
               count(grid, m, n, false);
    }

    private int count(int[][] grid, int m, int n, boolean upward) {
        int[][] dp = new int[m][n];
        int count = 0;

        // Process rows from bottom to top for normal pyramids.
        // Process rows from top to bottom for inverse pyramids.
        for (int r = upward ? m - 1 : 0;
             upward ? r >= 0 : r < m;
             r += upward ? -1 : 1) {

            for (int c = 0; c < n; c++) {

                if (grid[r][c] == 0) {
                    dp[r][c] = 0;
                    continue;
                }

                int nextRow = r + (upward ? 1 : -1);

                if (nextRow < 0 || nextRow >= m) {
                    dp[r][c] = 1;
                }
                else if (c == 0 || c == n - 1) {
                    dp[r][c] = 1;
                }
                else {
                    dp[r][c] = 1 + Math.min(
                        dp[nextRow][c - 1],
                        Math.min(
                            dp[nextRow][c],
                            dp[nextRow][c + 1]
                        )
                    );
                }

                count += dp[r][c] - 1;
            }
        }

        return count;
    }
}
