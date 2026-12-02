// clang-format off
// ============================================================================
// 1463. 摘樱桃 II - 方法二：动态规划（空间优化）
// 【算法思路】
// 第 i 行的状态 f[i][j1][j2] 仅依赖第 i - 1 行的状态，因此无需保存整个三维 DP 表。
// 使用两张 n x n 的二维表 f（上一行）和 g（当前行）交替滚动更新，每行计算完毕后交换 f 与 g，将空间复杂度降至 O(n^2)。
// 【图示推演】
// 初始: f[0][n-1] = grid[0][0] + grid[0][n-1], 其余为 -1
// 第 i 行: 由 f[y1][y2] 转移计算 g[j1][j2]
// 行末: swap(f, g)，原当前行成为下一轮的上一行
// 最终答案: 遍历 f 中所有位置的最大值
// 【复杂度分析】
// 时间复杂度：O(m * n^2)，空间复杂度：O(n^2)，其中 m、n 为网格行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    int cherryPickup(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> f(n, vector<int>(n, -1));
        vector<vector<int>> g(n, vector<int>(n, -1));
        f[0][n - 1] = grid[0][0] + grid[0][n - 1];
        for (int i = 1; i < m; ++i) {
            for (int j1 = 0; j1 < n; ++j1) {
                for (int j2 = 0; j2 < n; ++j2) {
                    // 计算当前行两位置可获得的樱桃数，同格不重复计算
                    int x = grid[i][j1] + (j1 == j2 ? 0 : grid[i][j2]);
                    for (int y1 = j1 - 1; y1 <= j1 + 1; ++y1) {
                        for (int y2 = j2 - 1; y2 <= j2 + 1; ++y2) {
                            if (y1 >= 0 && y1 < n && y2 >= 0 && y2 < n && f[y1][y2] != -1) {
                                // 由上一行状态 f 转移更新当前行状态 g
                                g[j1][j2] = max(g[j1][j2], f[y1][y2] + x);
                            }
                        }
                    }
                }
            }
            // 交换滚动数组，准备下一行递推
            swap(f, g);
        }
        int ans = 0;
        for (int j1 = 0; j1 < n; ++j1) {
            for (int j2 = 0; j2 < n; ++j2) {
                ans = max(ans, f[j1][j2]);
            }
        }
        return ans;
    }
};