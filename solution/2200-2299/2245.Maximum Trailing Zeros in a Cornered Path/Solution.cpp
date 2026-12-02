// clang-format off
// ============================================================================
// 2245. 转角路径的乘积中最多能有几个尾随零 - 方法一：行列前缀和 + 枚举拐点
// 【算法思路】
// 乘积的尾随零个数等于质因子 2 与质因子 5 总数的较小值 min(cnt2, cnt5)；由于网格全为正整数，最优转角路径必然从某边界出发，经拐点 (i, j) 转向后直达另一边界。
// 预处理四个前缀和数组 r2, r5（行前缀）与 c2, c5（列前缀），分别记录每行、每列中因子 2 和因子 5 的累计个数。
// 枚举每个格子 (i, j) 作为拐点，用前缀和 O(1) 拼接出「左+上、左+下、右+上、右+下」四种转角路径（拐点本身只计入一次），取 min(因子2总数, 因子5总数) 的最大值。
// 【图示推演】
// 以拐点 (i, j) 为中心的四种转角组合（注意不重复计算 (i, j)）：
//   a (左+上): 行 [1..j] + 列 [1..i-1]
//   b (左+下): 行 [1..j] + 列 [i+1..m]
//   c (右+上): 行 [j+1..n] + 列 [1..i]
//   d (右+下): 行 [j..n] + 列 [i+1..m]
// 对所有 (i, j) 取 max(a, b, c, d) 即得最大尾随零数目。
// 【复杂度分析】
// 时间复杂度：O(mn)，其中 m, n 为网格行列数，每个格子分解 2/5 因子为 O(log grid[i][j])。
// 空间复杂度：O(mn)，用于存储四个 (m+1) x (n+1) 的前缀和数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxTrailingZeros(vector<vector<int>>& grid) {
        int m = grid.size(), n = grid[0].size();
        vector<vector<int>> r2(m + 1, vector<int>(n + 1));
        vector<vector<int>> c2(m + 1, vector<int>(n + 1));
        vector<vector<int>> r5(m + 1, vector<int>(n + 1));
        vector<vector<int>> c5(m + 1, vector<int>(n + 1));
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                int x = grid[i - 1][j - 1];
                int s2 = 0, s5 = 0;
                // 统计当前格子的质因子 2 与质因子 5 的个数
                for (; x % 2 == 0; x /= 2) {
                    ++s2;
                }
                for (; x % 5 == 0; x /= 5) {
                    ++s5;
                }
                // 更新行前缀和 r2/r5 与列前缀和 c2/c5
                r2[i][j] = r2[i][j - 1] + s2;
                c2[i][j] = c2[i - 1][j] + s2;
                r5[i][j] = r5[i][j - 1] + s5;
                c5[i][j] = c5[i - 1][j] + s5;
            }
        }
        int ans = 0;
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 枚举拐点 (i, j) 对应的四种转角路径（左+上、左+下、右+上、右+下）
                int a = min(r2[i][j] + c2[i - 1][j], r5[i][j] + c5[i - 1][j]);
                int b = min(r2[i][j] + c2[m][j] - c2[i][j], r5[i][j] + c5[m][j] - c5[i][j]);
                int c = min(r2[i][n] - r2[i][j] + c2[i][j], r5[i][n] - r5[i][j] + c5[i][j]);
                int d = min(r2[i][n] - r2[i][j - 1] + c2[m][j] - c2[i][j], r5[i][n] - r5[i][j - 1] + c5[m][j] - c5[i][j]);
                ans = max({ans, a, b, c, d});
            }
        }
        return ans;
    }
};