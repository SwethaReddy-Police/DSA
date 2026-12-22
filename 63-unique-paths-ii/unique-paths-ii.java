class Solution {
    int dp[][];
    int find(int m, int n, int i, int j, int grid[][]) {
        if (i >= m || j >= n || grid[i][j] == 1) return 0;
        if (i == m - 1 && j == n - 1) return 1;
        if (dp[i][j] != -1) return dp[i][j];
        int down = find(m, n, i + 1, j, grid);
        int right = find(m, n, i, j + 1, grid);
        return dp[i][j] = down + right;
    }
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        dp = new int[m][n];
        for (int arr[] : dp) {
            Arrays.fill(arr, -1);
        }
        return find(m, n, 0, 0, obstacleGrid);
    }
}