// ============================================================================
// 2600. K 件物品的最大和 - 方法一：贪心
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
