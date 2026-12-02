// clang-format off
// ============================================================================
// 2328. 网格图中递增路径的数目 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, j) 表示从格子 (i, j) 出发的严格递增路径总数，用二维数组 f 缓存已计算结果。
// 每个格子自身构成一条长度为 1 的路径，故初值为 1；再向四个相邻方向扩展，若邻居 (x, y) 严格大于 grid[i][j]，则累加 dfs(x, y) 并对 10^9 + 7 取模。
// 由于严格递增关系构成有向无环图（DAG），每个格子仅计算一次，最终将所有格子的 dfs(i, j) 之和取模即可。
// 【图示推演】
// grid = [[1, 1], [3, 4]]
// dfs(1,1)[值4] = 1 (无更大邻居)
// dfs(1,0)[值3] = 1 + dfs(1,1) = 2
// dfs(0,1)[值1] = 1 + dfs(1,1) = 2
// dfs(0,0)[值1] = 1 + dfs(1,0) = 3 => 总路径数 = 1 + 2 + 2 + 3 = 8
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子最多计算一次，每次检查 4 个方向。
// 空间复杂度：O(m * n)，记忆化数组与递归栈最坏占用 O(m * n) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int countPaths(vector<vector<int>>& grid) {
        const int mod = 1e9 + 7;
        int m = grid.size(), n = grid[0].size();
        int f[m][n];
        memset(f, 0, sizeof(f));
        function<int(int, int)> dfs = [&](int i, int j) -> int {
            if (f[i][j]) {
                // 命中记忆化缓存直接返回
                return f[i][j];
            }
            int ans = 1;
            int dirs[5] = {-1, 0, 1, 0, -1};
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[i][j] < grid[x][y]) {
                    // 仅向严格更大的相邻格子转移并累加路径数
                    ans = (ans + dfs(x, y)) % mod;
                }
            }
            return f[i][j] = ans;
        };
        int ans = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 汇总从网格每个格子出发的严格递增路径总数
                ans = (ans + dfs(i, j)) % mod;
            }
        }
        return ans;
    }
};
