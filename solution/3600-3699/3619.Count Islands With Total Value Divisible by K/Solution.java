// clang-format off
// ============================================================================
// 3619. 总价值可以被 K 整除的岛屿数目 - 方法一：DFS
// 【算法思路】
// 遍历整个网格，遇到值大于 0 的未访问陆地格子时，启动深度优先搜索（DFS）统计整座四连通岛屿的总价值。
// 在访问每个陆地格子时，先将其价值累加到总和 s 中（使用 64 位整数防止溢出），并立即将该格置为 0 标记已访问，随后递归扩展上、下、左、右四个方向；若整座岛屿总价值能被 k 整除，则答案加一。
// 【图示推演】
// 示例 grid = [[0,2,1],[0,5,0]], k = 5：
//   (0,1)=2 -> 置0, s=2 -> 扩展右(0,2)=1 -> 置0, s=3
//                       -> 扩展下(1,1)=5 -> 置0, s=8
//   岛屿总价值 s = 8, 8 % 5 != 0 -> 不计入答案
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子至多被访问一次；空间复杂度：O(mn)，最坏情况下递归调用栈深度为 mn。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int[][] grid;
    // 四方向偏移数组：上、右、下、左
    private final int[] dirs = {-1, 0, 1, 0, -1};

    public int countIslands(int[][] grid, int k) {
        m = grid.length;
        n = grid[0].length;
        this.grid = grid;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 发现未访问岛屿且总价值能被 k 整除时计数加一
                if (grid[i][j] > 0 && dfs(i, j) % k == 0) {
                    ++ans;
                }
            }
        }
        return ans;
    }

    private long dfs(int i, int j) {
        long s = grid[i][j];
        // 原地清零标记已访问，避免重复统计
        grid[i][j] = 0;
        for (int d = 0; d < 4; ++d) {
            int x = i + dirs[d], y = j + dirs[d + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] > 0) {
                // 递归累加相邻陆地的价值总和
                s += dfs(x, y);
            }
        }
        return s;
    }
}
