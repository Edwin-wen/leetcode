// clang-format off
// ============================================================================
// 1438. 绝对差不超过限制的最长连续子数组 - 方法一：有序集合 + 滑动窗口
// 【算法思路】
// 子数组内任意两元素最大绝对差等于窗口最大值减去最小值，且随窗口扩张单调不减。
// 枚举右端点 i 将 nums[i] 加入有序多重集合，当集合最大值与最小值之差超过 limit 时，不断移除左端点 nums[j] 并右移 j，维护最长合法窗口长度。
// 【图示推演】
// nums = [8, 2, 4, 7], limit = 4
// i=0: 窗口 [8], 极差 0 <= 4, ans = 1
// i=1: 窗口 [8,2], 极差 6 > 4 -> 移除 8, j=1, 窗口 [2], 极差 0 <= 4, ans = 1
// i=2: 窗口 [2,4], 极差 2 <= 4, ans = 2
// i=3: 窗口 [2,4,7], 极差 5 > 4 -> 移除 2, j=2, 窗口 [4,7], 极差 3 <= 4, ans = 2
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public int longestSubarray(int[] nums, int limit) {
        TreeMap<Integer, Integer> tm = new TreeMap<>();
        int ans = 0;
        for (int i = 0, j = 0; i < nums.length; ++i) {
            // 将右端点元素计数加一加入 TreeMap
            tm.merge(nums[i], 1, Integer::sum);
            // 极差超过 limit 时不断移除左端点并收缩窗口
            for (; tm.lastKey() - tm.firstKey() > limit; ++j) {
                if (tm.merge(nums[j], -1, Integer::sum) == 0) {
                    tm.remove(nums[j]);
                }
            }
            // 更新最长合法子数组长度
            ans = Math.max(ans, i - j + 1);
        }
        return ans;
    }
}