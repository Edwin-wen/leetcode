// clang-format off
// ============================================================================
// 3882. 网格图中最小异或路径 - 方法二：动态规划（滚动数组）
// 【算法思路】
// 在方法一的状态定义下，计算第 i 行状态仅依赖上一行 (i - 1) 的正上方格子与当前行 i 的正左方格子，因此可将第一维压缩为长度为 2 的滚动数组 f[i & 1][j][k]。
// 复用行槽位前先将当前状态 f[i & 1][j][k] 清零，再从上方 f[(i - 1) & 1][j][k ^ x] 与左方 f[i & 1][j - 1][k ^ x] 转移，最终在 f[(m - 1) & 1][n - 1] 中找最小可达 k。
// 【图示推演】
// 以 grid = [[1, 2], [3, 4]] 为例（滚动维度 i & 1）：
//   i=0 写入行 0：f[0][0][1]=true, f[0][1][3]=true
//   i=1 写入行 1（先清零）：f[1][0][2]=true, f[1][1][6]=true, f[1][1][7]=true
//   扫描 f[1][1]，首个为真的下标为 6
// 【复杂度分析】
// 时间复杂度：O(m * n * mx)，空间复杂度：O(n * mx)，其中 mx <= 1024。
// ============================================================================
// clang-format on

class Solution {
public:
    int minCost(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        int mx = 0;
        for (auto& row : grid) {
            for (int x : row) {
                mx = max(mx, x);
            }
        }
        // 计算路径异或值的上界 mx（大于最大格值的最小 2 的幂）
        mx = 1 << bit_width(static_cast<unsigned>(mx));
        // 使用两行滚动数组压缩空间至 O(n * mx)
        vector<vector<vector<char>>> f(2, vector<vector<char>>(n, vector<char>(mx, 0)));
        f[0][0][grid[0][0]] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int x = grid[i][j];
                if (i > 0 || j > 0) {
                    for (int k = 0; k < mx; k++) {
                        // 复用滚动槽位前先清空旧行残留状态
                        f[i & 1][j][k] = 0;
                        // 从上一行正上方格子转移当前异或值 k
                        if (i > 0 && f[(i - 1) & 1][j][k ^ x]) {
                            f[i & 1][j][k] = 1;
                        }
                        // 从当前行正左方格子转移当前异或值 k
                        if (j > 0 && f[i & 1][j - 1][k ^ x]) {
                            f[i & 1][j][k] = 1;
                        }
                    }
                }
            }
        }
        for (int k = 0;; k++) {
            if (f[(m - 1) & 1][n - 1][k]) {
                return k;
            }
        }
    }
};
