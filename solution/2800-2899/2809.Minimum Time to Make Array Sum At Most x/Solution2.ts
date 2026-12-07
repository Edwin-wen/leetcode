// ============================================================================
// 2809. 使数组和小于等于 x 的最少时间 - 方法二：排序 + 动态规划空间优化
//
// 【算法思路】
// 在方法一按 nums2 升序排序的基础上，观察到状态转移 f[i][j] 仅依赖上一行的 f[i-1][j] 和 f[i-1][j-1]。
// 因此可将二维数组压缩为一维滚动数组 f[j]，内层循环 j 从 n 倒序枚举至 1，保证转移时 f[j-1] 仍为上一行的值。
// 最后从小到大枚举操作次数 j，返回首个满足 s1 + s2 * j - f[j] <= x 的 j。
//
// 【图示推演】
// 一维滚动更新 (倒序 j = n..1):
//   f[j] = max(f[j], f[j-1] + a + b * j)
// 倒序遍历避免同一元素在当前轮被重复累加，空间由 O(n^2) 降至 O(n)。
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

function minimumTime(nums1: number[], nums2: number[], x: number): number {
    const n = nums1.length;
    const f: number[] = new Array(n + 1).fill(0);
    const nums: number[][] = [];
    for (let i = 0; i < n; ++i) {
        nums.push([nums1[i], nums2[i]]);
    }
    // 按 nums2 升序排序，使增长率大的元素尽量靠后清零
    nums.sort((a, b) => a[1] - b[1]);
    for (const [a, b] of nums) {
        // 倒序枚举操作次数 j，实现一维滚动数组空间优化
        for (let j = n; j > 0; --j) {
            f[j] = Math.max(f[j], f[j - 1] + a + b * j);
        }
    }
    const s1 = nums1.reduce((a, b) => a + b, 0);
    const s2 = nums2.reduce((a, b) => a + b, 0);
    for (let j = 0; j <= n; ++j) {
        // 检查第 j 秒的最小可能数组和是否不超过 x
        if (s1 + s2 * j - f[j] <= x) {
            return j;
        }
    }
    return -1;
}
