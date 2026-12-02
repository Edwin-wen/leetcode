// ============================================================================
// 1035. 不相交的线 - 方法一：动态规划
//
// 【算法思路】
// 两条连线不相交等价于所连元素在 nums1 和 nums2 中的下标同时严格递增，因此最大不相交连线数本质上就是两数组的最长公共子序列（LCS）长度。
// 定义 f[i][j] 表示 nums1 前 i 个元素与 nums2 前 j 个元素的最大连线数：若 nums1[i-1] == nums2[j-1]，则 f[i][j] = f[i-1][j-1] + 1；否则取 f[i-1][j] 与 f[i][j-1] 的较大值。
//
// 【图示推演】
// 示例：nums1 = [1, 4, 2], nums2 = [1, 2, 4]
// DP 表 f (行: nums1, 列: nums2):
//     0 1 2 4
//   0 0 0 0 0
//   1 0 1 1 1
//   4 0 1 1 2
//   2 0 1 2 2  => f[3][3] = 2
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，其中 m、n 分别为 nums1 和 nums2 的长度。
// - 空间复杂度：O(mn)，用于存储二维 DP 数组 f。
// ============================================================================

/**
 * @param {number[]} nums1
 * @param {number[]} nums2
 * @return {number}
 */
var maxUncrossedLines = function (nums1, nums2) {
    const m = nums1.length;
    const n = nums2.length;
    // f[i][j] 表示 nums1 前 i 个数与 nums2 前 j 个数的最大连线数
    const f = Array.from({ length: m + 1 }, () => Array(n + 1).fill(0));
    for (let i = 1; i <= m; ++i) {
        for (let j = 1; j <= n; ++j) {
            if (nums1[i - 1] === nums2[j - 1]) {
                // 末尾两数相等，可在前序状态基础上新增一条连线
                f[i][j] = f[i - 1][j - 1] + 1;
            } else {
                // 末尾两数不等，继承舍弃其中一侧末尾元素后的较优解
                f[i][j] = Math.max(f[i - 1][j], f[i][j - 1]);
            }
        }
    }
    return f[m][n];
};
