// clang-format off
// ============================================================================
// 1155. 掷骰子等于目标和的方法数 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示投掷前 i 个骰子、点数总和恰好为 j 的方案数，初始状态 f[0][0] = 1。
// 枚举第 i 个骰子的点数 h ∈ [1, min(j, k)]，状态转移方程为 f[i][j] = Σ f[i - 1][j - h] (mod 10^9 + 7)，最终答案为 f[n][target]。
// 【图示推演】
// 以 n = 2, k = 6, target = 7 为例：
//   i = 0: f[0][0] = 1
//   i = 1: f[1][1..6] = 1（单骰子点数 1~6 各 1 种）
//   i = 2, j = 7: 枚举 h = 1..6 -> Σ f[1][7 - h] = f[1][6]+...+f[1][1] = 6。
// 【复杂度分析】
// 时间复杂度：O(n * k * target)；空间复杂度：O(n * target)。
// ============================================================================
// clang-format on

class Solution {
public:
    int numRollsToTarget(int n, int k, int target) {
        const int mod = 1e9 + 7;
        int f[n + 1][target + 1];
        memset(f, 0, sizeof f);
        // 0 个骰子组成和为 0 的方案数为 1
        f[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            // 前 i 个骰子能达到的最大和不超过 min(target, i * k)
            for (int j = 1; j <= min(target, i * k); ++j) {
                for (int h = 1; h <= min(j, k); ++h) {
                    // 枚举第 i 个骰子点数 h 并累加转移方案数
                    f[i][j] = (f[i][j] + f[i - 1][j - h]) % mod;
                }
            }
        }
        return f[n][target];
    }
};