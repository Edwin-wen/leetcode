// clang-format off
// ============================================================================
// 3209. 子数组按位与值为 K 的数目 - 方法一：哈希表 + 枚举
// 【算法思路】
// 固定子数组右端点 r，随着左端点 l 向左扩展，区间按位与值单调不增。
// 由于元素值不超过 10^9，二进制位至多 30 位，因此以 r 结尾的不同按位与值至多约 30 种。
// 用哈希表 pre 维护以上一元素为右端点的「按位与值 -> 出现次数」，遍历到 x 时将 pre 中每个键与 x 相与并累加计数到 cur，再计入单元素子数组 x，最后将 cur[k] 累加进答案。
// 【图示推演】
// 以 nums = [1, 1, 2], k = 1 为例：
// x = 1: cur = {1: 1}, ans += 1 -> ans = 1
// x = 1: cur = {1&1: 1, 1: 1} = {1: 2}, ans += 2 -> ans = 3
// x = 2: cur = {1&2: 2, 2: 1} = {0: 2, 2: 1}, ans += 0 -> ans = 3
// 【复杂度分析】
// 时间复杂度 O(n log M)，空间复杂度 O(log M)，其中 n 为数组长度，M 为数组最大值。
// ============================================================================
// clang-format on

class Solution {
    public long countSubarrays(int[] nums, int k) {
        long ans = 0;
        // pre 记录以上一元素结尾的各按位与值出现次数
        Map<Integer, Integer> pre = new HashMap<>();
        for (int x : nums) {
            Map<Integer, Integer> cur = new HashMap<>();
            for (var e : pre.entrySet()) {
                int y = e.getKey(), v = e.getValue();
                // 将旧与值 y 与当前元素 x 相与后合并计数
                cur.merge(x & y, v, Integer::sum);
            }
            // 计入单元素子数组 [x]
            cur.merge(x, 1, Integer::sum);
            // 累加按位与值为 k 的子数组数目
            ans += cur.getOrDefault(k, 0);
            pre = cur;
        }
        return ans;
    }
}