// clang-format off
// ============================================================================
// 2898. 最大线性股票得分 - 方法一：哈希表
//
// 【题目描述】
// 给定一个 1-indexed 整数数组 prices，其中 prices[i] 是第 i 天某只股票的价格。你的任务是 线性 地选择 prices 中的一些元素。
//
// 一个选择 indexes，其中 indexes 是一个 1-indexed 整数数组，长度为 k，是数组 [1, 2, ..., n] 的子序列，如果以下条件成立，那么它是 线性 的：
//
// - 对于每个 1 < j <= k，prices[indexes[j]] - prices[indexes[j - 1]] == indexes[j] - indexes[j - 1]。
//
// 数组的 子序列 是经由原数组删除一些元素（可能不删除）而产生的新数组，且删除不改变其余元素相对顺序。
//
// 选择 indexes 的 得分 等于以下数组的总和：[prices[indexes[1]], prices[indexes[2]], ..., prices[indexes[k]]。
//
// 返回 线性选择的 最大得分。
//
// 示例 1：
//
// 输入： prices = [1,5,3,7,8]
// 输出： 20
// 解释： 我们可以选择索引[2,4,5]。我们可以证明我们的选择是线性的：
// 对于j = 2，我们有：
// indexes[2] - indexes[1] = 4 - 2 = 2。
// prices[4] - prices[2] = 7 - 5 = 2。
// 对于j = 3，我们有：
// indexes[3] - indexes[2] = 5 - 4 = 1。
// prices[5] - prices[4] = 8 - 7 = 1。
// 元素的总和是：prices[2] + prices[4] + prices[5] = 20。
// 可以证明线性选择的最大和是20。
//
// 示例 2：
//
// 输入： prices = [5,6,7,8,9]
// 输出： 35
// 解释： 我们可以选择所有索引[1,2,3,4,5]。因为每个元素与前一个元素的差异恰好为1，所以我们的选择是线性的。
// 所有元素的总和是35，这是每个选择的最大可能总和。
//
// 提示：
//
// - 1 <= prices.length <= 10^5
//
// - 1 <= prices[i] <= 10^9
//
// 【算法思路】
// 线性条件 prices[j] - prices[i] == j - i 等价于 prices[j] - j == prices[i] - i。
// 因此所有属于同一线性子序列的元素必然具有相同的特征值 prices[i] - i，且由于 prices[i] > 0，选中该组内的全部元素总得分最大。
// 使用哈希表 cnt 按 key = prices[i] - i 累加所有 prices[i]，最后返回哈希表中的最大值即可。
//
// 【图示推演】
// 示例：prices = [1, 5, 3, 7, 8]（0-indexed 下标 0..4）
// i=0: 1-0=1 -> cnt[1] = 1
// i=1: 5-1=4 -> cnt[4] = 5
// i=2: 3-2=1 -> cnt[1] = 1+3 = 4
// i=3: 7-3=4 -> cnt[4] = 5+7 = 12
// i=4: 8-4=4 -> cnt[4] = 12+8 = 20 => 最大得分 20
//
// 【复杂度分析】
// - 时间复杂度：O(n)，单次遍历数组并统计哈希表最大值。
// - 空间复杂度：O(n)，哈希表最多存储 n 个不同分组。
// ============================================================================
// clang-format on

class Solution {
    public long maxScore(int[] prices) {
        Map<Integer, Long> cnt = new HashMap<>();
        for (int i = 0; i < prices.length; ++i) {
            // 按 prices[i] - i 分组累加价格（用 long 防溢出）
            cnt.merge(prices[i] - i, (long) prices[i], Long::sum);
        }
        long ans = 0;
        for (long v : cnt.values()) {
            // 取所有分组中的最大得分
            ans = Math.max(ans, v);
        }
        return ans;
    }
}