// clang-format off
// ============================================================================
// 2898. 最大线性股票得分 - 方法一：哈希表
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