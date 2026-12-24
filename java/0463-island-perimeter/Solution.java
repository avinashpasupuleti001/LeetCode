class Solution {
    public int islandPerimeter(int[][] grid) {
        int[][] visited = new int[grid.length][grid[0].length];
        int[] ans = {0};

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {

                if (grid[i][j] == 1 && visited[i][j] == 0) {
                    fun(i, j, grid, visited, ans);
                }
            }
        }

        return ans[0];
    }

    public static void fun(int i, int j, int[][] grid,
                           int[][] visited, int[] ans) {

        if (i < 0 || j < 0 || i >= grid.length ||
            j >= grid[0].length || grid[i][j] == 0) {
            ans[0]++;
            return;
        }

        if (visited[i][j] == 1) {
            return;
        }

        visited[i][j] = 1;

        // All 4 directions
        fun(i + 1, j, grid, visited, ans);
        fun(i, j + 1, grid, visited, ans);
        fun(i - 1, j, grid, visited, ans);
        fun(i, j - 1, grid, visited, ans);
    }
}