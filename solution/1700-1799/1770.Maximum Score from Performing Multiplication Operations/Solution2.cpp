// clang-format off
// ============================================================================
// 1770. 执行乘法运算的最大分数 - 方法二：动态规划
//
// 【算法思路】
// 定义 f[i][j] 表示从 nums 头部取了 i 个元素、从尾部取了 j 个元素时的最大得分，初始 f[0][0] = 0，其余为 -inf。
// 第 k = i + j - 1 步（0-based）的最后一次选择要么来自头部（由 f[i-1][j] 转移），要么来自尾部（由 f[i][j-1] 转移）。
// 按 i 从 0 到 m、j 从 0 到 m - i 填表，并在所有满足 i + j == m 的终止状态中取最大值。
//
// 【图示推演】
// 以 nums = [1, 2, 3], multipliers = [3, 2, 1] 为例：
//   f[0][0] = 0
//   f[0][1] = 0 + 3*3 = 9,   f[1][0] = 0 + 1*3 = 3
//   f[0][2] = 9 + 2*2 = 13,  f[1][1] = max(9+1*2, 3+3*2) = 11
//   f[0][3] = 13 + 1*1 = 14 -> 终止态最大值 ans = 14
//
// 【复杂度分析】
// 时间复杂度：O(m^2)，两层循环枚举所有满足 i + j <= m 的状态。
// 空间复杂度：O(m^2)，二维 DP 数组 f 占用 O(m^2) 空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int maximumScore(vector<int>& nums, vector<int>& multipliers) {
        const int inf = 1 << 30;
        int n = nums.size(), m = multipliers.size();
        vector<vector<int>> f(m + 1, vector<int>(m + 1, -inf));
        f[0][0] = 0;
        int ans = -inf;
        for (int i = 0; i <= m; ++i) {
            for (int j = 0; j <= m - i; ++j) {
                int k = i + j - 1;
                if (i > 0) {
                    // 从头部取第 i 个元素，由 f[i-1][j] 转移
                    f[i][j] = max(f[i][j], f[i - 1][j] + multipliers[k] * nums[i - 1]);
                }
                if (j > 0) {
                    // 从尾部取第 j 个元素，由 f[i][j-1] 转移
                    f[i][j] = max(f[i][j], f[i][j - 1] + multipliers[k] * nums[n - j]);
                }
                if (i + j == m) {
                    // 在所有完成 m 次操作的状态 (i + j == m) 中更新最大值
                    ans = max(ans, f[i][j]);
                }
            }
        }
        return ans;
    }
};