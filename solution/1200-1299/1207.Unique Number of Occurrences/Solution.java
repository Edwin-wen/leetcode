// clang-format off
// ============================================================================
// 1207. 独一无二的出现次数 - 方法一：哈希表 + 集合判重
// 【算法思路】
// 1. 遍历数组 arr，使用哈希表 cnt 统计每个不同数值出现的次数。
// 2. 将所有频次存入哈希集合 vis（或逐个检查是否已出现），当且仅当不同频次的个数等于不同数值的个数时返回 true。
// 【图示推演】
// arr = [1, 2, 2, 1, 1, 3]
// 频次统计 cnt: {1: 3, 2: 2, 3: 1}
// 频次集合 vis: {3, 2, 1}, 大小 3 == cnt 大小 3 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，n 为数组 arr 的长度；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        // 统计每个元素的出现次数
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : arr) {
            cnt.merge(x, 1, Integer::sum);
        }
        // 频次去重后的集合大小等于不同元素个数即满足唯一性
        return new HashSet<>(cnt.values()).size() == cnt.size();
    }
}