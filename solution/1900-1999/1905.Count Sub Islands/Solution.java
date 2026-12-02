// clang-format off
// ============================================================================
// 1905. 统计子岛屿 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// grid2 中的一座岛屿是子岛屿，当且仅当该连通块中的每一个陆地格子在 grid1 对应位置也都是 1。
// 遍历 grid2，每遇到未访问的陆地格子 (i, j) 就启动一次 DFS：将沿途访问过的 grid2 格子置为 0 防止重复访问，并将整座岛所有格子对应的 grid1[x][y] 按位与（注意不要短路，必须把整座岛完整淹没）。
// 若整座岛的按位与结果为 1，则子岛屿计数加 1。
//
// 【图示推演】
// grid1: [[1,1,0],[0,1,1]]   grid2: [[1,1,0],[1,1,0]]
// 从 (0,0) 启动 DFS 遍历 grid2 的连通块 {(0,0),(0,1),(1,0),(1,1)}:
// 对应 grid1 值分别为 1, 1, 0, 1 -> 按位与 ok = 1 & 1 & 0 & 1 = 0
// 该岛不是子岛屿，且整座岛已在 grid2 中全部置 0
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，每个格子至多被访问一次。
// - 空间复杂度：O(m * n)，最坏情况下递归调用栈的深度。
// ============================================================================
// clang-format on

class Solution {
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private int[][] grid1;
    private int[][] grid2;
    private int m;
    private int n;

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        m = grid1.length;
        n = grid1[0].length;
        this.grid1 = grid1;
        this.grid2 = grid2;
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid2[i][j] == 1) {
                    // 对 grid2 中每座未访问岛屿执行 DFS 并累加子岛屿数
                    ans += dfs(i, j);
                }
            }
        }
        return ans;
    }

    private int dfs(int i, int j) {
        // 记录当前格在 grid1 中的值并淹没 grid2 当前格
        int ok = grid1[i][j];
        grid2[i][j] = 0;
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y] == 1) {
                // 用按位与合并四邻结果，确保整座岛被完整标记
                ok &= dfs(x, y);
            }
        }
        return ok;
    }
}
