// ============================================================================
// 1493. 删掉一个元素以后全为 1 的最长子数组 - 方法一：枚举
// 【算法思路】
// 题目要求必须恰好删除一个元素，删除下标 i 后得到的连续 1 长度等于其左侧连续 1 个数与右侧连续 1 个数之和。
// 预处理前缀数组 left[i]（以 nums[i-1] 结尾的连续 1 长度）和后缀数组 right[i]（以 nums[i] 开头的连续 1 长度），枚举删除位置 i 取 left[i] + right[i+1] 的最大值。
// 【图示推演】
// nums  = [1, 1, 0, 1]
// left  = [0, 1, 2, 0, 1]
// right = [2, 1, 0, 1, 0]
// 删除 i=2: left[2] + right[3] = 2 + 1 = 3 (最大)
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组长度。
// ============================================================================

function longestSubarray(nums: number[]): number {
    const n = nums.length;
    const left: number[] = Array(n + 1).fill(0);
    const right: number[] = Array(n + 1).fill(0);
    for (let i = 1; i <= n; ++i) {
        if (nums[i - 1]) {
            // 递推前缀连续 1 个数
            left[i] = left[i - 1] + 1;
        }
    }
    for (let i = n - 1; ~i; --i) {
        if (nums[i]) {
            // 递推后缀连续 1 个数
            right[i] = right[i + 1] + 1;
        }
    }
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        // 枚举删除位置 i，拼接左右连续 1 取最大值
        ans = Math.max(ans, left[i] + right[i + 1]);
    }
    return ans;
}
