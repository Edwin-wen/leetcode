// clang-format off
// ============================================================================
// 879. 盈利计划 - 方法二：三维动态规划
//
// 【算法思路】
// 定义 f[i][j][k] 表示从前 i 个工作中选择、使用不超过 j 名员工、且至少产生 k 利润的方案数。
// 初始化：不选任何工作时，对任意人数上限 j（0 <= j <= n），至少产生 0 利润的方案数均为 1，即 f[0][j][0] = 1。
// 状态转移：不选第 i 个工作时继承 f[i-1][j][k]；若 j >= group[i-1]，则选第 i 个工作时前 i-1 个工作只需至少产生 max(0, k - profit[i-1]) 的利润，累加 f[i-1][j - group[i-1]][max(0, k - profit[i-1])] 并取模。
//
// 【图示推演】
// 示例：n = 5, minProfit = 3, group = [2, 2], profit = [2, 3]
// 初始 i=0: f[0][0..5][0] = 1（其余为 0）
// i=1 (g=2, p=2): j>=2 时 f[1][j][1..2] += f[0][j-2][0] = 1
// i=2 (g=2, p=3): j=5, k=3 -> f[2][5][3] = f[1][5][3](0) + f[1][3][0](2) = 2
// 最终返回 f[2][5][3] = 2
//
// 【复杂度分析】
// - 时间复杂度：O(m * n * minProfit)，三重循环遍历所有状态。
// - 空间复杂度：O(m * n * minProfit)，三维 DP 数组占用空间。
// ============================================================================
// clang-format on

class Solution {
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        final int mod = (int) 1e9 + 7;
        int m = group.length;
        int[][][] f = new int[m + 1][n + 1][minProfit + 1];
        for (int j = 0; j <= n; ++j) {
            // 初始化：前 0 个工作在任意人数上限下至少 0 利润有 1 种空方案
            f[0][j][0] = 1;
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                for (int k = 0; k <= minProfit; ++k) {
                    // 不选第 i 个工作，继承上一层状态
                    f[i][j][k] = f[i - 1][j][k];
                    if (j >= group[i - 1]) {
                        f[i][j][k]
                            = (f[i][j][k]
                                  // 选第 i 个工作，利润需求不足 0 时截断为 0
                                  + f[i - 1][j - group[i - 1]][Math.max(0, k - profit[i - 1])])
                            % mod;
                    }
                }
            }
        }
        return f[m][n][minProfit];
    }
}