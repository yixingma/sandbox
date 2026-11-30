package com.matcha.leetcode.dp;

/**
 * 63. Unique Paths II
 * <p>
 * You are given an m x n integer array grid. There is a robot initially located at the top-left
 * corner (i.e., grid[0][0]). The robot tries to move to the bottom-right corner (i.e.,
 * grid[m - 1][n - 1]). The robot can only move either down or right at any point in time.
 * <p>
 * An obstacle and space are marked as 1 or 0 respectively in grid. A path that the robot takes
 * cannot include any square that is an obstacle.
 * Return the number of possible unique paths that the robot can take to reach the bottom-right
 * corner.
 * <p>
 * Example 1:
 * Input: obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
 * Output: 2
 * Explanation: There is one obstacle in the middle of the 3x3 grid above.
 * There are two ways to reach the bottom-right corner:
 * 1. Right -> Right -> Down -> Down
 * 2. Down -> Down -> Right -> Right
 * <p>
 * Example 2:
 * Input: obstacleGrid = [[0,1],[0,0]]
 * Output: 1
 */
public class LC63_UniquePathsII {

    /**
     * 2D DP: dp[i][j] is ways to reach cell (i, j) from (0, 0) without stepping on obstacles.
     * Time O(m * n), space O(m * n).
     */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if (obstacleGrid == null || obstacleGrid.length == 0 || obstacleGrid[0].length == 0) {
            return 0;
        }
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        if (obstacleGrid[0][0] == 1 || obstacleGrid[m - 1][n - 1] == 1) {
            return 0;
        }

        int[][] dp = new int[m][n];
        for (int i = 0; i < m && obstacleGrid[i][0] == 0; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n && obstacleGrid[0][j] == 0; j++) {
            dp[0][j] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 0) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}
