// ============================================================================
// 2600. K 件物品的最大和 - 方法一：贪心
//
// 【题目描述】
// 袋子中装有一些物品，每个物品上都标记着数字 1 、0 或 -1 。
//
// 给你四个非负整数 numOnes 、numZeros 、numNegOnes 和 k 。
//
// 袋子最初包含：
//
// - numOnes 件标记为 1 的物品。
//
// - numZeros 件标记为 0 的物品。
//
// - numNegOnes 件标记为 -1 的物品。
//
// 现计划从这些物品中恰好选出 k 件物品。返回所有可行方案中，物品上所标记数字之和的最大值。
//
// 示例 1：
//
// 输入：numOnes = 3, numZeros = 2, numNegOnes = 0, k = 2
// 输出：2
// 解释：袋子中的物品分别标记为 {1, 1, 1, 0, 0} 。取 2 件标记为 1 的物品，得到的数字之和为 2 。
// 可以证明 2 是所有可行方案中的最大值。
//
// 示例 2：
//
// 输入：numOnes = 3, numZeros = 2, numNegOnes = 0, k = 4
// 输出：3
// 解释：袋子中的物品分别标记为 {1, 1, 1, 0, 0} 。取 3 件标记为 1 的物品，1 件标记为 0 的物品，得到的数字之和为 3 。
// 可以证明 3 是所有可行方案中的最大值。
//
// 提示：
//
// - 0 <= numOnes, numZeros, numNegOnes <= 50
//
// - 0 <= k <= numOnes + numZeros + numNegOnes
//
// 【算法思路】
// 1. 为最大化选出的 k 件物品之和，应按数值从大到小贪心选取：优先选 1，其次选 0，最后不得已才选 -1。
// 2. 若 numOnes >= k，全选 1 得和为 k；否则若 numOnes + numZeros >= k，选完所有 1 后用 0 补齐，和仍为 numOnes。
// 3. 若仍不足 k 件，则必须选 k - numOnes - numZeros 件 -1，总和为 numOnes - (k - numOnes - numZeros)。
//
// 【图示推演】
// 示例1: numOnes=3, numZeros=2, numNegOnes=0, k=2 -> 3 >= 2，返回 2
// 示例2: numOnes=3, numZeros=2, numNegOnes=0, k=4 -> 选 3 个 1 和 1 个 0，返回 3
// 示例3: numOnes=2, numZeros=1, numNegOnes=3, k=5 -> 选 2 个 1、1 个 0、2 个 -1，返回 0
//
// 【复杂度分析】
// 时间复杂度：O(1)，空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn k_items_with_maximum_sum(
        num_ones: i32,
        num_zeros: i32,
        num_neg_ones: i32,
        k: i32,
    ) -> i32 {
        // 仅选 1 即可满足 k 件
        if num_ones > k {
            return k;
        }

        // 选完 1 后用 0 补齐，总和仍为 num_ones
        if num_ones + num_zeros > k {
            return num_ones;
        }

        // 剩余件数选 -1，从总和中扣除
        num_ones - (k - num_ones - num_zeros)
    }
}
