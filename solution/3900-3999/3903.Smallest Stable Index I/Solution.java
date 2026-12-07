// clang-format off
// ============================================================================
// 3903. 最小稳定下标 I - 方法一：预处理 + 枚举
// 【算法思路】
// 下标 i 的不稳定值为前缀最大值 max(nums[0..i]) 与后缀最小值 min(nums[i..n-1]) 之差。
// 先从右向左递推预处理后缀最小值数组 right，再从左向右遍历同时维护前缀最大值 left，首次遇到 left - right[i] <= k 时返回 i，否则返回 -1。
// 【图示推演】
// 以 nums = [5, 0, 1, 4], k = 3 为例：
// 后缀最小值 right = [0, 0, 1, 4]
// i=0: left=5, 5-0=5 > 3
// i=1: left=5, 5-0=5 > 3
// i=2: left=5, 5-1=4 > 3
// i=3: left=5, 5-4=1 <= 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，前后各遍历一次。
// 空间复杂度：O(n)，用于存储后缀最小值数组 right。
// ============================================================================
// clang-format on

class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] right = new int[n];
        right[n - 1] = nums[n - 1];

        // 从右向左预处理后缀最小值 right[i] = min(nums[i..n-1])
        for (int i = n - 2; i >= 0; i--) {
            right[i] = Math.min(right[i + 1], nums[i]);
        }

        int left = 0;
        for (int i = 0; i < n; i++) {
            // 从左向右维护前缀最大值 left = max(nums[0..i])
            left = Math.max(left, nums[i]);
            // 首次满足不稳定值不超过 k 即为最小稳定下标
            if (left - right[i] <= k) {
                return i;
            }
        }
        return -1;
    }
}
