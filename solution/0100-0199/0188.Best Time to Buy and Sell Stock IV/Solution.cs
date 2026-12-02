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

public class Solution {
    private int[,,] f;
    private int[] prices;
    private int n;

    public int MaxProfit(int k, int[] prices) {
        n = prices.Length;
        f = new int[n, k + 1, 2];
        this.prices = prices;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j <= k; ++j) {
                f[i, j, 0] = -1;
                f[i, j, 1] = -1;
            }
        }
        return dfs(0, k, 0);
    }

    private int dfs(int i, int j, int k) {
        // 天数越界，剩余天数为 0，收益为 0
        if (i >= n) {
            return 0;
        }
        // 若该状态已计算过则直接复用缓存结果
        if (f[i, j, k] != -1) {
            return f[i, j, k];
        }
        int ans = dfs(i + 1, j, k);
        if (k > 0) {
            // 持仓状态尝试今天卖出，获得 prices[i] 并转为空仓
            ans = Math.Max(ans, prices[i] + dfs(i + 1, j, 0));
        }
        else if (j > 0) {
            // 空仓且还有买入配额时尝试今天买入，扣减配额 j 并转为持仓
            ans = Math.Max(ans, -prices[i] + dfs(i + 1, j - 1, 1));
        }
        return f[i, j, k] = ans;
    }
}
