// clang-format off
// ============================================================================
// 714. 买卖股票的最佳时机含手续费 - 方法一：记忆化搜索
//
// 【算法思路】
// 每天只需关心两个核心状态：当前下标 i（第 i 天）以及当前是否持有股票 j（0 表示空仓，1 表示持仓）。
// 定义 dfs(i, j) 表示从第 i 天开始在状态 j 下最终能获得的最大利润：
// 1) 边界：当 i >= n 时无股可交易，返回 0；
// 2) 转移：每天可以选择「不动」即 dfs(i + 1, j)；若当前持仓（j == 1）还可选择「卖出并扣除手续费」，收益为 prices[i] + dfs(i + 1, 0) - fee；若当前空仓（j == 0）还可选择「买入」，收益为 -prices[i] + dfs(i + 1, 1)。取最大者记忆化存入 f[i][j]。
// 最终从第 0 天空仓出发，答案为 dfs(0, 0)。
//
// 【图示推演】
// 示例：prices = [1, 3, 2, 8, 4, 9], fee = 2
// dfs(0,0) -> 买入(-1) -> dfs(1,1) -> 持有至 i=3 卖出(+8-2=6) -> dfs(4,0)
//   -> i=4 买入(-4) -> i=5 卖出(+9-2=7) -> 总收益 = (-1+6) + (-4+7) = 8
//
// 【复杂度分析】
// - 时间复杂度：O(n)，共有 2n 个状态，每个状态在记忆化后只计算一次。
// - 空间复杂度：O(n)，记忆化数组 f 与递归调用栈均占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    private Integer[][] f;
    private int[] prices;
    private int fee;

    public int maxProfit(int[] prices, int fee) {
        f = new Integer[prices.length][2];
        this.prices = prices;
        this.fee = fee;
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        if (i >= prices.length) {
            return 0;
        }
        // 查表命中则直接复用已算出的子问题利润
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = dfs(i + 1, j);
        // 持仓时比较继续持有与今日卖出（扣手续费）
        if (j > 0) {
            ans = Math.max(ans, prices[i] + dfs(i + 1, 0) - fee);
        // 空仓时比较继续观望与今日买入
        } else {
            ans = Math.max(ans, -prices[i] + dfs(i + 1, 1));
        }
        // 记忆化记录并返回
        return f[i][j] = ans;
    }
}
