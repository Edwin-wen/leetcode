// clang-format off
// ============================================================================
// 2367. 等差三元组的数目 - 方法一：暴力枚举
//
// 【算法思路】
// 数组长度 n <= 200，可直接三重循环枚举所有满足 i < j < k 的下标三元组。
// 判断 nums[j] - nums[i] == diff 且 nums[k] - nums[j] == diff，若同时成立则答案加一。
//
// 【图示推演】
// 示例：nums = [0, 1, 4, 6, 7, 10], diff = 3
//   (i=1, j=2, k=4): nums=[1, 4, 7] -> 4-1=3 且 7-4=3 -> 合法 (ans=1)
//   (i=2, j=4, k=5): nums=[4, 7, 10] -> 7-4=3 且 10-7=3 -> 合法 (ans=2)
//   其余三元组均不满足公差为 3 -> 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n^3)，三重循环枚举所有三元组。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            // 三重循环枚举所有满足 i < j < k 的三元组
            for (int j = i + 1; j < n; ++j) {
                for (int k = j + 1; k < n; ++k) {
                    // 验证两段差值是否均等于 diff
                    if (nums[j] - nums[i] == diff && nums[k] - nums[j] == diff) {
                        // 合法等差三元组计数加一
                        ++ans;
                    }
                }
            }
        }
        return ans;
    }
}