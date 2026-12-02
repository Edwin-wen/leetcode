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
public:
    int countSubIslands(vector<vector<int>>& grid1, vector<vector<int>>& grid2) {
        int m = grid1.size(), n = grid1[0].size();
        int ans = 0;
        int dirs[5] = {-1, 0, 1, 0, -1};
        function<int(int, int)> dfs = [&](int i, int j) {
            // 用 ok 记录当前连通块是否全部落在 grid1 陆地上，并淹没当前格
            int ok = grid1[i][j];
            grid2[i][j] = 0;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y]) {
                    // 递归遍历四邻并按位与汇总合法性（不短路以淹没整座岛）
                    ok &= dfs(x, y);
                }
            }
            return ok;
        };
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid2[i][j]) {
                    // 每遇到 grid2 新岛屿，启动 DFS 并累加结果
                    ans += dfs(i, j);
                }
            }
        }
        return ans;
    }
};
