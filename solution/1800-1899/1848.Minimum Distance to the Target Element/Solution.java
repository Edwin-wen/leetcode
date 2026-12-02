// clang-format off
// ============================================================================
// 1848. 到目标元素的最小距离 - 方法一：一次遍历
//
// 【算法思路】
// 1. 遍历数组 nums 的每个元素，若 nums[i] == target，则计算当前下标 i 到 start 的绝对距离 |i - start|。
// 2. 维护所有满足条件位置的最小距离 ans，遍历结束后直接返回。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4, 5], target = 5, start = 3 为例：
//   i=0..3: nums[i] != 5，跳过
//   i=4: nums[4] == 5 -> |4 - 3| = 1，ans = min(5, 1) = 1
//   遍历结束，返回 ans = 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int n = nums.length;
        int ans = n;
        for (int i = 0; i < n; ++i) {
            // 匹配到 target 时计算与 start 的距离
            if (nums[i] == target) {
                // 维护最小绝对距离
                ans = Math.min(ans, Math.abs(i - start));
            }
        }
        return ans;
    }
}