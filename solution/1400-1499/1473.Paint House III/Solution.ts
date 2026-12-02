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

function minCost(houses: number[], cost: number[][], m: number, n: number, target: number): number {
    const inf = 1 << 30;
    // 初始化三维 DP 数组 f[i][j][k] 为无穷大
    const f: number[][][] = new Array(m)
        .fill(0)
        .map(() => new Array(n + 1).fill(0).map(() => new Array(target + 1).fill(inf)));
    // 初始化第 0 栋房子的初始花费
    if (houses[0] === 0) {
        for (let j = 1; j <= n; ++j) {
            f[0][j][1] = cost[0][j - 1];
        }
    } else {
        f[0][houses[0]][1] = 0;
    }
    for (let i = 1; i < m; ++i) {
        if (houses[i] === 0) {
            for (let j = 1; j <= n; ++j) {
                for (let k = 1; k <= Math.min(target, i + 1); ++k) {
                    for (let j0 = 1; j0 <= n; ++j0) {
                        if (j0 === j) {
                            // 同色延续街区，花费累加 cost[i][j-1]
                            f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k] + cost[i][j - 1]);
                        } else {
                            // 异色开启新街区，从 k-1 转移而来
                            f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j0][k - 1] + cost[i][j - 1]);
                        }
                    }
                }
            }
        } else {
            const j = houses[i];
            for (let k = 1; k <= Math.min(target, i + 1); ++k) {
                for (let j0 = 1; j0 <= n; ++j0) {
                    if (j0 === j) {
                        f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k]);
                    } else {
                        f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j0][k - 1]);
                    }
                }
            }
        }
    }
    let ans = inf;
    for (let j = 1; j <= n; ++j) {
        // 在最后一栋的所有颜色中取 target 街区最小花费
        ans = Math.min(ans, f[m - 1][j][target]);
    }
    return ans >= inf ? -1 : ans;
}
