class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length, total = 0;
        int[][] dp = new int[m][n], inv = new int[m][n];

        // Regular pyramids
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r < m - 1 && c > 0 && c < n - 1 && grid[r + 1][c] == 1) {
                        dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    } else {
                        dp[r][c] = 1;
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        // Inverse pyramids
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r > 0 && c > 0 && c < n - 1 && grid[r - 1][c] == 1) {
                        inv[r][c] = 1 + Math.min(inv[r - 1][c - 1], inv[r - 1][c + 1]);
                    } else {
                        inv[r][c] = 1;
                    }
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}
