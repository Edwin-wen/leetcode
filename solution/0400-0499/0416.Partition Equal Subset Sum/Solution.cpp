// clang-format off
// ============================================================================
// 416. 分割等和子集 - 方法一：动态规划（二维 0-1 背包）
//
// 【算法思路】
// 将数组分割为两个和相等的子集，等价于从数组中选出若干元素使之和恰好等于总和的一半 m = s / 2。
// 若数组总和 s 为奇数，则不可能平分，直接返回 false。
// 定义 f[i][j] 表示前 i 个数中能否选出若干数使之和恰好为 j（初值 f[0][0] = true），转移方程为 f[i][j] = f[i-1][j] || (j >= x && f[i-1][j-x])，最终返回 f[n][m]。
//
// 【图示推演】
// 以 nums = [1, 5, 11, 5] 为例（s = 22，目标 m = 11）：
//   i\j |  0  1  2  3  4  5  6  7  8  9 10 11
//   ----+------------------------------------
//   0   |  T  F  F  F  F  F  F  F  F  F  F  F
//   1(1)|  T  T  F  F  F  F  F  F  F  F  F  F
//   2(5)|  T  T  F  F  F  T  T  F  F  F  F  F
//   3(11|  T  T  F  F  F  T  T  F  F  F  F  T  <- f[3][11] = true
//
// 【复杂度分析】
// 时间复杂度：O(n * m)，n 为数组长度，m = sum(nums) / 2。
// 空间复杂度：O(n * m)，二维状态数组占用的空间。
// ============================================================================
// clang-format on

class Solution {
public:
    bool canPartition(vector<int>& nums) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        // 总和为奇数时无法拆分成两个相等的整数子集
        if (s % 2 == 1) {
            return false;
        }
        int n = nums.size();
        int m = s >> 1;
        bool f[n + 1][m + 1];
        memset(f, false, sizeof(f));
        // 前 0 个数只能凑出和为 0 的空集
        f[0][0] = true;
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];
            for (int j = 0; j <= m; ++j) {
                // 不选第 i 个数继承 f[i-1][j]；选则要求 j >= x 并由 f[i-1][j-x] 转移
                f[i][j] = f[i - 1][j] || (j >= x && f[i - 1][j - x]);
            }
        }
        return f[n][m];
    }
};