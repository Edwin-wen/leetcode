// clang-format off
// ============================================================================
// 2909. 元素和最小的山形三元组 II - 方法一：预处理 + 枚举
//
// 【算法思路】
// 本题与 2908 题题意相同但数据规模扩大至 n <= 10^5，必须使用线性做法：固定峰顶 i 后，最小和一定由左侧最小值 left 与右侧最小值 right[i + 1] 组成。
// 先倒序预处理后缀最小值数组 right，再正序扫描同时维护前缀最小值 left，对每个满足 left < nums[i] 且 right[i + 1] < nums[i] 的峰顶更新最小元素和。
//
// 【图示推演】
// 以 nums = [5, 4, 8, 7, 10, 2] 为例：
//   后缀最小值 right = [2, 2, 2, 2, 2, 2, inf]
//   正序枚举峰顶 i：
//     i=2 (8):  left=4 < 8 且 right[3]=2 < 8  -> ans = 4+8+2 = 14
//     i=3 (7):  left=4 < 7 且 right[4]=2 < 7  -> ans = min(14, 4+7+2) = 13
//     i=4 (10): left=4 < 10 且 right[5]=2 < 10 -> ans = min(13, 4+10+2) = 13
//   最终返回 13
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，正反各遍历数组一次。
// 空间复杂度：O(n)，用于存储后缀最小值数组 right。
// ============================================================================
// clang-format on

class Solution {
    public int minimumSum(int[] nums) {
        int n = nums.length;
        int[] right = new int[n + 1];
        final int inf = 1 << 30;
        right[n] = inf;
        for (int i = n - 1; i >= 0; --i) {
            // 倒序预处理 nums[i..n-1] 的后缀最小值
            right[i] = Math.min(right[i + 1], nums[i]);
        }
        int ans = inf, left = inf;
        for (int i = 0; i < n; ++i) {
            // 若左侧最小值与右侧最小值均严格小于当前峰顶，则更新最小三元组和
            if (left < nums[i] && right[i + 1] < nums[i]) {
                ans = Math.min(ans, left + nums[i] + right[i + 1]);
            }
            // 更新前缀最小值 left
            left = Math.min(left, nums[i]);
        }
        return ans == inf ? -1 : ans;
    }
}