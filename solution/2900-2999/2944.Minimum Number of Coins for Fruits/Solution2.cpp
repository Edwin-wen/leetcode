// clang-format off
// ============================================================================
// 2944. 购买水果需要的最少金币数 - 方法二：原地动态规划
//
// 【算法思路】
// 将方法一的记忆化搜索改写为自底向上的动态规划，直接复用原数组 prices 存储 DP 状态（prices[i - 1] 表示从第 i 个水果买到末尾的最少金币数）。
// 对于 i > (n - 1) / 2，2 * i >= n，prices[i - 1] 本身已是终态；从 i = (n - 1) / 2 倒序递推至 1，令 prices[i - 1] += min(prices[i..2i])，最终返回 prices[0]。
//
// 【图示推演】
// 以 prices = [1, 10, 1, 1] (n = 4) 为例：
//   (n - 1) // 2 = 1，倒序仅需更新 i = 1：
//     prices[0] += min(prices[1], prices[2]) = 1 + min(10, 1) = 2
//   最终返回 prices[0] = 2
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为水果数量。
// 空间复杂度：O(1)，原地复用输入数组，仅使用常数级额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimumCoins(vector<int>& prices) {
        int n = prices.size();
        // 从 (n-1)/2 倒序递推，原地复用 prices 存储 DP 状态
        for (int i = (n - 1) / 2; i; --i) {
            // 累加后续合法区间 [i, 2i] 内的最小总花费
            prices[i - 1] += *min_element(prices.begin() + i, prices.begin() + 2 * i + 1);
        }
        return prices[0];
    }
};