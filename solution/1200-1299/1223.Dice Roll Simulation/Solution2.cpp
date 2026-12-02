// clang-format off
// ============================================================================
// 1223. 掷骰子模拟 - 方法二：动态规划（前缀递推）
// 【算法思路】
// 1. 定义 f[i][j][x] 表示前 i 次投掷结束后，最后一次点数为 j 且已连续出现 x 次的合法序列数；边界 f[1][j][1] = 1 (1 <= j <= 6)。
// 2. 对 i = 2..n 枚举上一状态 (j, x) 与当前点数 k：若 k != j 则累加到 f[i][k][1]；若 k == j 且 x + 1 <= rollMax[j-1] 则累加到 f[i][j][x+1]。最终求和所有 f[n][j][x]。
// 【图示推演】
// i = 1: f[1][1..6][1] = 1
// i = 2: 从 f[1][j][1] 向 k != j 转移得 f[2][k][1] += 1；向 k == j (若 rollMax[j-1] >= 2) 转移得 f[2][j][2] += 1
// 累加 i = n 层所有合法 (j, x) 状态即得总方案数
// 【复杂度分析】
// 时间复杂度：O(n * 6^2 * M)；空间复杂度：O(n * 6 * M)。
// ============================================================================
// clang-format on

class Solution {
public:
    int dieSimulator(int n, vector<int>& rollMax) {
        int f[n + 1][7][16];
        memset(f, 0, sizeof f);
        for (int j = 1; j <= 6; ++j) {
            // 边界：第 1 次掷出任意点数 j 且连续 1 次的方案数为 1
            f[1][j][1] = 1;
        }
        const int mod = 1e9 + 7;
        for (int i = 2; i <= n; ++i) {
            for (int j = 1; j <= 6; ++j) {
                for (int x = 1; x <= rollMax[j - 1]; ++x) {
                    for (int k = 1; k <= 6; ++k) {
                        if (k != j) {
                            // 换面转移到 f[i][k][1]
                            f[i][k][1] = (f[i][k][1] + f[i - 1][j][x]) % mod;
                        } else if (x + 1 <= rollMax[j - 1]) {
                            // 未超 rollMax 上限时续面转移到 f[i][j][x+1]
                            f[i][j][x + 1] = (f[i][j][x + 1] + f[i - 1][j][x]) % mod;
                        }
                    }
                }
            }
        }
        int ans = 0;
        for (int j = 1; j <= 6; ++j) {
            for (int x = 1; x <= rollMax[j - 1]; ++x) {
                ans = (ans + f[n][j][x]) % mod;
            }
        }
        return ans;
    }
};