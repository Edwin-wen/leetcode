// clang-format off
// ============================================================================
// 3728. 边界与内部和相等的稳定子数组 - 方法一：前缀和 + 哈希表 + 枚举
//
// 【算法思路】
// 设前缀和 s[i] = sum(capacity[0..i-1])。子数组 [l..r]（r - l >= 2）稳定的充要条件为：
// capacity[l] == capacity[r] 且 s[r] - s[l + 1] == capacity[l]，即 capacity[l] + s[l + 1] == s[r]。
// 枚举右端点 r（从 2 到 n-1），先将刚满足长度 >= 3 的左端点 l = r - 2 对应的二元组
// (capacity[l], capacity[l] + s[l + 1]) 记入哈希表，再查询 (capacity[r], s[r]) 的出现次数累加到答案。
//
// 【图示推演】
// 以 capacity = [9, 3, 3, 3, 9] 为例，前缀和 s = [0, 9, 12, 15, 18, 27]：
// r = 2, l = 0: 插入 (9, 9+9=18)，查询 (3, 12) -> 0
// r = 3, l = 1: 插入 (3, 3+12=15)，查询 (3, 15) -> 1（子数组 [3,3,3]）
// r = 4, l = 2: 插入 (3, 3+15=18)，查询 (9, 18) -> 1（子数组 [9,3,3,3,9]）
// 总计返回 2。
//
// 【复杂度分析】
// 时间复杂度：O(n)，预处理前缀和与单次枚举右端点均为线性时间。
// 空间复杂度：O(n)，用于存储前缀和数组与哈希表。
// ============================================================================
// clang-format on

class Solution {
    public long countStableSubarrays(int[] capacity) {
        int n = capacity.length;
        long[] s = new long[n + 1];
        for (int i = 1; i <= n; ++i) {
            // 预处理前缀和数组 s
            s[i] = s[i - 1] + capacity[i - 1];
        }
        Map<Pair<Integer, Long>, Integer> cnt = new HashMap<>();
        long ans = 0;
        for (int r = 2; r < n; ++r) {
            int l = r - 2;
            // 记录左端点 l = r - 2 的特征对 (capacity[l], capacity[l] + s[l+1])
            cnt.merge(new Pair<>(capacity[l], capacity[l] + s[l + 1]), 1, Integer::sum);
            // 查询与右端点 r 匹配的左端点数量并累加
            ans += cnt.getOrDefault(new Pair<>(capacity[r], s[r]), 0);
        }
        return ans;
    }
}
