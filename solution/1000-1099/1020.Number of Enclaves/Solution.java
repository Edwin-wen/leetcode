// clang-format off
// ============================================================================
// 1020. 飞地的数量 - 方法一：DFS
//
// 【算法思路】
// 飞地是指无法通过移动离开网格边界的陆地单元格，其补集恰为「与网格四条边界连通的陆地单元格」。
// 因此从网格的上、下、左、右四条边界上的每一个陆地（值为 1）出发，执行深度优先搜索（DFS），将所有可达的陆地原地淹没标记为 0。
// 四条边界全部处理完毕后，网格中仍然保持为 1 的单元格均无法到达边界，统计剩余 1 的总数即为飞地数量。
//
// 【图示推演】
// 以 grid = [[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]] 为例：
// 边界上的陆地仅有 (1, 0)：
// DFS((1,0)) 将 grid[1][0] 标为 0，其上下左右均无 1。
// 最终网格剩余的 1 位于 (1,2), (2,1), (2,2)，共 3 个。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多被访问并淹没一次。
// 空间复杂度：O(m * n)，最坏情况下递归调用栈深度为 m * n。
// ============================================================================
// clang-format on

class Solution {
    private int[][] grid;

    public int numEnclaves(int[][] grid) {
        this.grid = grid;
        int m = grid.length, n = grid[0].length;
        // 从第一行与最后一行边界上的陆地开始 DFS 淹没
        for (int j = 0; j < n; j++) {
            for (int i : List.of(0, m - 1)) {
                if (grid[i][j] == 1) {
                    dfs(i, j);
                }
            }
        }
        // 从第一列与最后一列边界上的陆地开始 DFS 淹没
        for (int i = 0; i < m; i++) {
            for (int j : List.of(0, n - 1)) {
                if (grid[i][j] == 1) {
                    dfs(i, j);
                }
            }
        }
        int ans = 0;
        // 累计剩余未被访问到的陆地 1 的总数
        for (var row : grid) {
            for (int x : row) {
                ans += x;
            }
        }
        return ans;
    }

    private void dfs(int i, int j) {
        // 将当前陆地置 0 标记已访问，随后向四方向递归
        grid[i][j] = 0;
        final int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; k++) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length && grid[x][y] == 1) {
                dfs(x, y);
            }
        }
    }
}
