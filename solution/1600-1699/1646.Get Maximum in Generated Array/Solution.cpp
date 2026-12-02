// clang-format off
// ============================================================================
// 1646. 获取生成数组中的最大值 - 方法一：按规则递推模拟
// 【算法思路】
// 当 n < 2 时，生成数组的最大值直接就是 n。当 n >= 2 时，创建长度为 n + 1 的数组 nums，初始化 nums[0] = 0、nums[1] = 1。
// 按题意从 i = 2 遍历到 n：若 i 为偶数，nums[i] = nums[i / 2]；若 i 为奇数，nums[i] = nums[i / 2] + nums[i / 2 + 1]。最终返回数组最大值。
// 【图示推演】
// n = 7:
// nums[0]=0, nums[1]=1
// i=2(偶): nums[1]=1;       i=3(奇): nums[1]+nums[2]=2
// i=4(偶): nums[2]=1;       i=5(奇): nums[2]+nums[3]=3
// i=6(偶): nums[3]=2;       i=7(奇): nums[3]+nums[4]=3
// nums = [0,1,1,2,1,3,2,3] -> max = 3
// 【复杂度分析】
// 时间复杂度：O(n)，线性递推填充数组并求最大值。
// 空间复杂度：O(n)，用于存储生成数组 nums。
// ============================================================================
// clang-format on

class Solution {
public:
    int getMaximumGenerated(int n) {
        // 特判 n < 2，此时最大值即为 n
        if (n < 2) {
            return n;
        }
        int nums[n + 1];
        nums[0] = 0;
        nums[1] = 1;
        for (int i = 2; i <= n; ++i) {
            // 按奇偶递推：偶数取半下标值，奇数取相邻两项之和
            nums[i] = i % 2 == 0 ? nums[i >> 1] : nums[i >> 1] + nums[(i >> 1) + 1];
        }
        return *max_element(nums, nums + n + 1);
    }
};