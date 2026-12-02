// clang-format off
// ============================================================================
// 2291. 最大股票收益 - 方法一：动态规划
//
// 【算法思路】
// 每支股票最多买一次，花费为现价 present[i]，利润为 future[i] - present[i]，预算上限为 budget，属于标准 0-1 背包问题。
// 定义 f[i][j] 表示前 i 支股票在预算 j 下能获得的最大收益：不买第 i 支则继承 f[i-1][j]；若 j >= present[i-1]，可选择买入，转移为 max(f[i][j], f[i-1][j - present[i-1]] + future[i-1] - present[i-1])。
//
// 【图示推演】
// 以 present = [2, 2, 5], future = [3, 4, 10], budget = 6 为例（利润 [1, 2, 5]）：
//   i=1 (价2, 利1): f[1][2..6] = 1
//   i=2 (价2, 利2): f[2][2..3] = 2, f[2][4..6] = 1+2 = 3
//   i=3 (价5, 利5): f[3][5..6] = max(3, f[2][0..1]+5) = 5 -> 返回 f[3][6] = 5。
//
// 【复杂度分析】
// 时间复杂度：O(n * budget)，其中 n 为股票数量，budget 为预算上限。
// 空间复杂度：O(n * budget)，用于存储二维 DP 状态表 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumProfit(vector<int>& present, vector<int>& future, int budget) {
        int n = present.size();
        int f[n + 1][budget + 1];
        memset(f, 0, sizeof f);
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j <= budget; ++j) {
                // 不购买第 i 支股票，继承上一行的最大收益
                f[i][j] = f[i - 1][j];
                // 预算足够时，尝试购买第 i 支股票并取较大收益
                if (j >= present[i - 1]) {
                    f[i][j] = max(f[i][j], f[i - 1][j - present[i - 1]] + future[i - 1] - present[i - 1]);
                }
            }
        }
        // 返回考虑全部 n 支股票、预算为 budget 时的最大收益
        return f[n][budget];
    }
};