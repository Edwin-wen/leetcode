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

/**
 * @param {number[]} nums
 * @return {boolean}
 */
var canPartition = function (nums) {
    const s = nums.reduce((a, b) => a + b, 0);
    // 总和为奇数时不可能平分
    if (s % 2 === 1) {
        return false;
    }
    const n = nums.length;
    const m = s >> 1;
    const f = Array.from({ length: n + 1 }, () => Array(m + 1).fill(false));
    // 边界状态：0 个元素可凑成和 0
    f[0][0] = true;
    for (let i = 1; i <= n; ++i) {
        const x = nums[i - 1];
        for (let j = 0; j <= m; ++j) {
            // 分别考虑不选或选第 i 个元素 x 转移可达性
            f[i][j] = f[i - 1][j] || (j >= x && f[i - 1][j - x]);
        }
    }
    return f[n][m];
};
