// clang-format off
// ============================================================================
// 1223. 掷骰子模拟 - 方法三：动态规划（后缀倒推）
// 【算法思路】
// 1. 将方法一的记忆化搜索直接改写为自底向上的迭代 DP 以避免深递归栈溢出：f[i][j][x] 表示从第 i 次起、上次点数为 j 且已连续 x 次时完成剩余投掷的方案数。
// 2. 初始化边界 f[n][j][x] = 1，倒序枚举 i = n - 1..0，枚举下一次点数 k：换面加 f[i+1][k][1]，续面（满足 x < rollMax[j-1]）加 f[i+1][j][x+1]，最终返回 f[0][0][0]。
// 【图示推演】
// 边界层 i = n: 所有 f[n][j][x] = 1
// 倒推 i = n-1 -> 0: f[i][j][x] = sum(k!=j: f[i+1][k][1]) + (x < rollMax[j-1] ? f[i+1][j][x+1] : 0)
// 最终初态 f[0][0][0] 即为总方案数
// 【复杂度分析】
// 时间复杂度：O(n * 6^2 * M)；空间复杂度：O(n * 6 * M)。
// ============================================================================
// clang-format on

class Solution {
public:
    int dieSimulator(int n, vector<int>& rollMax) {
        const int mod = 1e9 + 7;
        vector<vector<vector<int>>> f(n + 1, vector<vector<int>>(7, vector<int>(16)));
        for (int j = 0; j < 7; ++j) {
            for (int x = 0; x < 16; ++x) {
                // 边界：掷完 n 次后剩余方案数均为 1
                f[n][j][x] = 1;
            }
        }
        for (int i = n - 1; i >= 0; --i) {
            for (int j = 0; j < 7; ++j) {
                for (int x = 0; x < 16; ++x) {
                    long ans = 0;
                    for (int k = 1; k <= 6; ++k) {
                        if (k != j) {
                            // 倒推换面转移 f[i+1][k][1]
                            ans += f[i + 1][k][1];
                        } else if (x < rollMax[j - 1]) {
                            // 倒推续面转移 f[i+1][j][x+1]
                            ans += f[i + 1][j][x + 1];
                        }
                    }
                    f[i][j][x] = ans % mod;
                }
            }
        }
        return f[0][0][0];
    }
};
