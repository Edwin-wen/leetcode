// clang-format off
// ============================================================================
// 1219. 黄金矿工 - 方法一：DFS 回溯
// 【算法思路】
// 1. 网格中最多只有 25 个含金单元格，可枚举每个含金格子作为起点进行深度优先搜索。
// 2. 进入格子 (i, j) 时暂存黄金量 v 并将 grid[i][j] 原地置 0 标记已访问，向四个方向递归取最大收益并加上 v，回溯时恢复 grid[i][j] = v。
// 【图示推演】
// grid = [[0,6,0], [5,8,7], [0,9,0]]
// 从 (2,1)=9 出发 -> 标记 0 -> 递归 (1,1)=8 -> 标记 0 -> 递归 (1,2)=7
// 收益 = 9 + 8 + 7 = 24，回溯依次恢复原值 -> 全局最大 24
// 【复杂度分析】
// 时间复杂度：O(mn + k * 3^k)，k <= 25 为含金格子数；空间复杂度：O(k)（递归栈深度）。
// ============================================================================
// clang-format on

class Solution {
public:
    int getMaximumGold(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        function<int(int, int)> dfs = [&](int i, int j) {
            if (i < 0 || i >= m || j < 0 || j >= n || !grid[i][j]) {
                return 0;
            }
            int v = grid[i][j];
            // 原地置 0 标记当前格子已访问，避免重复开采
            grid[i][j] = 0;
            // 向四个方向递归搜索并累加当前格子黄金量
            int ans = v + max({dfs(i - 1, j), dfs(i + 1, j), dfs(i, j - 1), dfs(i, j + 1)});
            // 回溯恢复现场，供其他路径重新访问
            grid[i][j] = v;
            return ans;
        };
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                ans = max(ans, dfs(i, j));
            }
        }
        return ans;
    }
};