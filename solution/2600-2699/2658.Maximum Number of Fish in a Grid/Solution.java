// clang-format off
// ============================================================================
// 2658. 网格图中鱼的最大数目 - 方法一：DFS
// 【算法思路】
// 渔夫从任意水域格子出发，可以捕捞其所在四连通水域块内的全部鱼，因此问题等价于求所有水域连通块的元素和的最大值。
// 遍历网格每个格子 (i, j)：若 grid[i][j] > 0，则启动 dfs(i, j) 累加当前格子鱼数并将其原地置 0 标记已访问，
// 再向四邻域递归累加连通水域的鱼数，最终对所有连通块取最大值即可。
// 【图示推演】
// grid = [[0,2,1,0], [4,0,0,3], [1,0,0,4], [0,3,2,0]]：
//   连通块 1: (0,1)+(0,2) = 2+1 = 3
//   连通块 2: (1,0)+(2,0) = 4+1 = 5
//   连通块 3: (1,3)+(2,3) = 3+4 = 7 (最大) -> 返回 7
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子至多访问一次。
// 空间复杂度：O(m * n)，最坏情况下 DFS 递归栈深度。
// ============================================================================
// clang-format on

class Solution {
    private int[][] grid;
    private int m;
    private int n;

    public int findMaxFish(int[][] grid) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 遇到未访问的水域格子即发起 DFS 统计连通块总鱼数
                if (grid[i][j] > 0) {
                    ans = Math.max(ans, dfs(i, j));
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j) {
        // 原地清零标记已捕捞，避免重复搜索
        int cnt = grid[i][j];
        grid[i][j] = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            // 向四个方向递归累加相邻水域鱼数
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] > 0) {
                cnt += dfs(x, y);
            }
        }
        return cnt;
    }
}