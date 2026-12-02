// clang-format off
// ============================================================================
// 494. 目标和 - 方法一：二维 0-1 背包动态规划
//
// 【算法思路】
// 设数组总和为 s，添加负号的元素之和为 x，则正号部分为 s - x，由 (s - x) - x = target 得 x = (s - target) / 2。
// 若 s < target 或 (s - target) 为奇数则无解返回 0；否则转为在前 m 个数中选出和恰好为 n = (s - target) / 2 的方案数，按 0-1 背包定义二维状态 f[i][j] 转移。
//
// 【图示推演】
// 以 nums = [1, 1, 1, 1, 1], target = 3 为例：
// 总和 s = 5，目标负号和 n = (5 - 3) / 2 = 1
// 初态 f[0][0] = 1；每新增一个 1：f[i][0] = f[i-1][0] = 1，f[i][1] = f[i-1][1] + f[i-1][0]
// 递推 5 步得 f[5][1] = 5（恰好选 1 个元素取负号的方案数）
//
// 【复杂度分析】
// 时间复杂度 O(m * n)，空间复杂度 O(m * n)，其中 m 为数组长度，n = (s - target) / 2。
// ============================================================================
// clang-format on

class Solution {
public:
    int findTargetSumWays(vector<int>& nums, int target) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        // s < target 或差值为奇数时无法凑出整数负号和，直接无解
        if (s < target || (s - target) % 2) {
            return 0;
        }
        int m = nums.size();
        int n = (s - target) / 2;
        int f[m + 1][n + 1];
        memset(f, 0, sizeof(f));
        // 前 0 个数凑出和为 0 的方案数为 1
        f[0][0] = 1;
        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                // 不选当前元素与可选时选当前元素的方案数相加
                f[i][j] = f[i - 1][j];
                if (j >= nums[i - 1]) {
                    f[i][j] += f[i - 1][j - nums[i - 1]];
                }
            }
        }
        return f[m][n];
    }
};