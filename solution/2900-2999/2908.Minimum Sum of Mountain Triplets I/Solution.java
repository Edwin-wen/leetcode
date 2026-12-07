// clang-format off
// ============================================================================
// 2908. 元素和最小的山形三元组 I - 方法一：预处理 + 枚举
//
// 【算法思路】
// 固定山形三元组的峰顶下标 i 后，要使三元组元素和最小，只需在左侧选取最小值 left，在右侧选取最小值 right[i + 1]，且满足二者均严格小于 nums[i]。
// 先倒序预处理后缀最小值数组 right，再正序枚举峰顶并同步维护前缀最小值 left；若两侧最小值均严格小于 nums[i]，则更新最小元素和。
//
// 【图示推演】
// 以 nums = [8, 6, 1, 5, 3] 为例：
//   倒序预处理后缀最小值 right = [1, 1, 1, 3, 3, inf]
//   正序枚举峰顶 i：
//     i=0 (8): left=inf, 无效 -> left=8
//     i=1 (6): left=8 >= 6, 无效 -> left=6
//     i=2 (1): left=6 >= 1, 无效 -> left=1
//     i=3 (5): left=1 < 5 且 right[4]=3 < 5 -> ans = min(inf, 1+5+3) = 9 -> left=1
//   最终返回 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，倒序预处理与正序枚举各遍历一次。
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
            // 若左侧最小值与右侧最小值均严格小于当前峰顶，则构成合法山形三元组
            if (left < nums[i] && right[i + 1] < nums[i]) {
                ans = Math.min(ans, left + nums[i] + right[i + 1]);
            }
            // 更新前缀最小值 left
            left = Math.min(left, nums[i]);
        }
        return ans == inf ? -1 : ans;
    }
}