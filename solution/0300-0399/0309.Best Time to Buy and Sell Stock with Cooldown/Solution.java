// clang-format off
// ============================================================================
// 309. 买卖股票的最佳时机含冷冻期 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示从第 i 天开始，当前持股状态为 j（0 表示空仓，1 表示持有一股）时能获得的最大利润。
// 每天有两种决策：1. 不做任何交易，转移至 dfs(i + 1, j)；2. 进行交易——若 j > 0（持股）则卖出，获得 prices[i] 并因冷冻期跳过第 i + 1 天直接进入 dfs(i + 2, 0)；若 j == 0（空仓）则买入，花费 prices[i] 并进入 dfs(i + 1, 1)。
// 使用二维记忆化表 f[i][j] 避免状态重复搜索，最终结果为 dfs(0, 0)。
//
// 【图示推演】
// 示例：prices = [1, 2, 3, 0, 2]
// dfs(0,0): 买入(-1) -> dfs(1,1): 不卖 -> dfs(2,1): 卖出(+3) 跳冷冻期到 dfs(4,0)
//           或 买入(-1) -> dfs(1,1): 卖出(+2) -> 跳冷冻期到 dfs(3,0): 买入(0) -> dfs(4,1): 卖出(+2)
// 后一条路径总利润 = -1 + 2 + 0 + 2 = 3
//
// 【复杂度分析】
// - 时间复杂度：O(n)，共有 2n 个状态，每个状态仅计算一次。
// - 空间复杂度：O(n)，记忆化数组与递归栈深度均为 O(n)。
// ============================================================================
// clang-format on

class Solution {
    private int[] prices;
    private Integer[][] f;

    public int maxProfit(int[] prices) {
        this.prices = prices;
        f = new Integer[prices.length][2];
        return dfs(0, 0);
    }

    private int dfs(int i, int j) {
        if (i >= prices.length) {
            return 0;
        }
        // 已缓存过状态 (i, j) 则直接返回
        if (f[i][j] != null) {
            return f[i][j];
        }
        int ans = dfs(i + 1, j);
        // 持股时尝试卖出，收益加 prices[i] 并从 i + 2 天空仓继续
        if (j > 0) {
            ans = Math.max(ans, prices[i] + dfs(i + 2, 0));
        // 空仓时尝试买入，收益减 prices[i] 并进入 i + 1 天持股
        } else {
            ans = Math.max(ans, -prices[i] + dfs(i + 1, 1));
        }
        return f[i][j] = ans;
    }
}
