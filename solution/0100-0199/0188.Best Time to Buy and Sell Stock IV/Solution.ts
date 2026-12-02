// ============================================================================
// 188. 买卖股票的最佳时机 IV - 方法一：记忆化搜索
//
// 【算法思路】
// 定义状态 dfs(i, j, k)：表示从第 i 天起、最多还能买入 j 次、且第 i 天开始前持有状态为 k（0 表示空仓，1 表示持有一股）时能获得的最大利润。目标为 dfs(0, k, 0)。
// 在第 i 天共有三类决策：不操作（转移到 dfs(i+1, j, k)）；若当前持有（k=1）则卖出获得 prices[i] 并转为空仓（j 不变，因为买入时已扣减交易次数）；若空仓且 j>0 则买入花费 prices[i] 并扣减 1 次交易机会。
// 使用三维记忆化表 f[i][j][k] 缓存已计算的状态，避免重叠子问题重复递归。
//
// 【图示推演】
// 示例：k = 2, prices = [2, 4, 1]
// dfs(0, 2, 0) 空仓，选买入 -> -2 + dfs(1, 1, 1)
//   dfs(1, 1, 1) 持仓，选卖出 -> +4 + dfs(2, 1, 0)
//     dfs(2, 1, 0) 末天不买 -> 0 -> 利润 = -2 + 4 = 2
// 若第 0 天不买 -> dfs(1, 2, 0) 最大利润为 0 -> 最终 max = 2
//
// 【复杂度分析】
// - 时间复杂度：O(nk)，状态总数 O(nk)，每个状态仅计算一次（n 为天数，k 为最大交易次数）。
// - 空间复杂度：O(nk)，记忆化表及递归栈深度均在 O(nk) 内。
// ============================================================================

function maxProfit(k: number, prices: number[]): number {
    const n = prices.length;
    const f = Array.from({ length: n }, () =>
        Array.from({ length: k + 1 }, () => Array.from({ length: 2 }, () => -1)),
    );
    const dfs = (i: number, j: number, k: number): number => {
        // 边界条件：无剩余交易日，返回 0
        if (i >= n) {
            return 0;
        }
        // 已缓存的状态直接返回
        if (f[i][j][k] !== -1) {
            return f[i][j][k];
        }
        let ans = dfs(i + 1, j, k);
        if (k) {
            // 持仓分支：今天卖出获得 prices[i]，状态切换为空仓 0
            ans = Math.max(ans, prices[i] + dfs(i + 1, j, 0));
        } else if (j) {
            // 空仓且 j > 0 分支：今天买入扣除 prices[i]，剩余买入次数减 1
            ans = Math.max(ans, -prices[i] + dfs(i + 1, j - 1, 1));
        }
        return (f[i][j][k] = ans);
    };
    return dfs(0, k, 0);
}
