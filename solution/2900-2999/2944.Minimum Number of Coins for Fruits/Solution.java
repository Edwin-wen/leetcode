// clang-format off
// ============================================================================
// 2944. 购买水果需要的最少金币数 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i)（1-based）表示购买第 i 个水果后，获得第 i..n 个所有水果所需的最少金币数，答案为 dfs(1)。
// 若 2 * i >= n，则买第 i 个水果即可免费覆盖到最后一个水果，直接返回 prices[i - 1]；否则下一次购买必须在 [i + 1, 2 * i + 1] 中选择，状态转移为 dfs(i) = prices[i - 1] + min_{j in [i+1, 2i+1]} dfs(j)，配合数组 f 记忆化。
//
// 【图示推演】
// 以 prices = [3, 1, 2] (n = 3) 为例：
//   dfs(1): 2*1 < 3，需从 j in [2, 3] 中选最小：
//     dfs(2): 2*2 >= 3 -> 返回 prices[1] = 1
//     dfs(3): 2*3 >= 3 -> 返回 prices[2] = 2
//   dfs(1) = prices[0] + min(1, 2) = 3 + 1 = 4
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为水果数量，共 n 个状态，每个状态枚举 O(n) 个后继。
// 空间复杂度：O(n)，用于存储记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
    private int[] prices;
    private int[] f;
    private int n;

    public int minimumCoins(int[] prices) {
        n = prices.length;
        f = new int[n + 1];
        this.prices = prices;
        return dfs(1);
    }

    private int dfs(int i) {
        // 买第 i 个水果即可免费覆盖到末尾，直接返回其价格
        if (i * 2 >= n) {
            return prices[i - 1];
        }
        if (f[i] == 0) {
            f[i] = 1 << 30;
            // 枚举下一次购买的水果 j in [i+1, 2i+1]
            for (int j = i + 1; j <= i * 2 + 1; ++j) {
                // 转移取最小总金币数并记忆化
                f[i] = Math.min(f[i], prices[i - 1] + dfs(j));
            }
        }
        return f[i];
    }
}