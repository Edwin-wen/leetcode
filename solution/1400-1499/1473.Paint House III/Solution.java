// clang-format off
// ============================================================================
// 1473. 粉刷房子 III - 方法一：动态规划
//
// 【算法思路】
// 1. 定义三维状态 f[i][j][k]：将前 i+1 栋房子（下标 0..i）涂色完成，第 i 栋颜色为 j（1..n），且恰好形成 k 个街区的最小总花费。
// 2. 初始化第 0 栋房子：若未涂色则对每种颜色 j 令 f[0][j][1] = cost[0][j-1]；若已涂色则仅 f[0][houses[0]][1] = 0，其余状态为无穷大。
// 3. 状态转移：遍历 i = 1..m-1，若第 i 栋未涂色则枚举当前颜色 j 并加上 cost[i][j-1]，若已涂色则颜色固定为 houses[i] 且花费为 0。
//    枚举街区数 k 和上一栋颜色 j0：若 j == j0 则街区数不变，从 f[i-1][j][k] 转移；若 j != j0 则新增街区，从 f[i-1][j0][k-1] 转移。
// 4. 最终在 f[m-1][1..n][target] 中取最小值，若仍为无穷大则说明无合法方案，返回 -1。
//
// 【图示推演】
// 状态转移示意（第 i 栋颜色 j，街区数 k，涂色花费 c）：
//   同色延续 (j0 == j) : f[i-1][j][k]   + c --╲
//                                              +--> min -> f[i][j][k]
//   异色新街区 (j0 != j): f[i-1][j0][k-1] + c --╱
//   边界：k <= min(target, i + 1)，已涂色房子 c = 0 且 j 固定。
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2 * target)，四层循环分别枚举房子、当前颜色、街区数与前一栋颜色。
// - 空间复杂度：O(m * n * target)，用于存储三维 DP 状态表。
// ============================================================================
// clang-format on

class Solution {
    public int minCost(int[] houses, int[][] cost, int m, int n, int target) {
        int[][][] f = new int[m][n + 1][target + 1];
        final int inf = 1 << 30;
        // 将三维 DP 表全部填充为无穷大 inf
        for (int[][] g : f) {
            for (int[] e : g) {
                Arrays.fill(e, inf);
            }
        }
        // 初始化第 0 栋房子的初始状态
        if (houses[0] == 0) {
            for (int j = 1; j <= n; ++j) {
                f[0][j][1] = cost[0][j - 1];
            }
        } else {
            f[0][houses[0]][1] = 0;
        }
        for (int i = 1; i < m; ++i) {
            if (houses[i] == 0) {
                for (int j = 1; j <= n; ++j) {
                    for (int k = 1; k <= Math.min(target, i + 1); ++k) {
                        for (int j0 = 1; j0 <= n; ++j0) {
                            if (j == j0) {
                                // 与上一栋同色时街区数不变，加上当前涂色花费
                                f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k] + cost[i][j - 1]);
                            } else {
                                // 与上一栋异色时街区数加 1，加上当前涂色花费
                                f[i][j][k]
                                    = Math.min(f[i][j][k], f[i - 1][j0][k - 1] + cost[i][j - 1]);
                            }
                        }
                    }
                }
            } else {
                int j = houses[i];
                for (int k = 1; k <= Math.min(target, i + 1); ++k) {
                    for (int j0 = 1; j0 <= n; ++j0) {
                        if (j == j0) {
                            f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k]);
                        } else {
                            f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j0][k - 1]);
                        }
                    }
                }
            }
        }
        int ans = inf;
        for (int j = 1; j <= n; ++j) {
            // 枚举最后一栋所有可能颜色，取 target 街区最小花费
            ans = Math.min(ans, f[m - 1][j][target]);
        }
        return ans >= inf ? -1 : ans;
    }
}