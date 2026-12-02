// clang-format off
// ============================================================================
// 1995. 统计特殊四元组 - 方法一：暴力枚举
//
// 【算法思路】
// 1. 数组长度 n <= 50，直接四重循环枚举所有满足 0 <= a < b < c < d < n 的四元组。
// 2. 检验 nums[a] + nums[b] + nums[c] == nums[d]，若成立则计数器加 1。
//
// 【图示推演】
// 示例：nums = [1, 2, 3, 6]
//   唯一组合 (a=0, b=1, c=2, d=3)：1 + 2 + 3 == 6 -> ans = 1
//   总枚举次数 C(n, 4) <= C(50, 4) = 230,300
//
// 【复杂度分析】
// 时间复杂度：O(n⁴)，其中 n 为数组长度。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int countQuadruplets(vector<int>& nums) {
        int ans = 0, n = nums.size();
        // 四重循环枚举所有满足 a < b < c < d 的下标四元组
        for (int a = 0; a < n - 3; ++a)
            for (int b = a + 1; b < n - 2; ++b)
                for (int c = b + 1; c < n - 1; ++c)
                    for (int d = c + 1; d < n; ++d)
                        // 判断三数之和是否等于 nums[d]
                        if (nums[a] + nums[b] + nums[c] == nums[d]) ++ans;
        return ans;
    }
};