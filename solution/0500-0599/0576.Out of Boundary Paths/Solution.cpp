// clang-format off
// ============================================================================
// 576. 出界的路径数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示球位于 (i, j) 且最多还能移动 k 步时，移出网格边界的路径数。
// 若当前位置已越界且 k >= 0，说明成功出界计 1 条路径；否则若仍在网格内但 k <= 0，计 0。
// 通过记忆化缓存状态 (i, j, k)，向四个方向转移并对 10^9 + 7 取模。
//
// 【图示推演】
//   m=2, n=2, maxMove=2, 起点 (0,0):
//   k=2: (0,0) 出界 2 条 (-1,0), (0,-1); 内部转移到 (1,0), (0,1) 且 k=1
//   k=1: (1,0) 出界 2 条 (2,0), (1,-1); (0,1) 出界 2 条 (-1,1), (0,2)
//   合计出界路径数 = 2 + 2 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度 O(m * n * maxMove)，空间复杂度 O(m * n * maxMove)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findPaths(int m, int n, int maxMove, int startRow, int startColumn) {
        int f[m][n][maxMove + 1];
        memset(f, -1, sizeof(f));
        const int mod = 1e9 + 7;
        const int dirs[5] = {-1, 0, 1, 0, -1};
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> int {
            // 越界且剩余步数非负时贡献 1 条合法出界路径
            if (i < 0 || i >= m || j < 0 || j >= n) {
                return k >= 0;
            }
            if (k <= 0) {
                return 0;
            }
            // 命中记忆化缓存则直接返回，避免重复搜索
            if (f[i][j][k] != -1) {
                return f[i][j][k];
            }
            int ans = 0;
            // 向四个相邻方向移动一步并累加路径数取模
            for (int d = 0; d < 4; ++d) {
                int x = i + dirs[d], y = j + dirs[d + 1];
                ans = (ans + dfs(x, y, k - 1)) % mod;
            }
            return f[i][j][k] = ans;
        };
        return dfs(startRow, startColumn, maxMove);
    }
};
