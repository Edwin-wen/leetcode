// ============================================================================
// 2598. 执行操作后的最大 MEX - 方法一：计数
//
// 【算法思路】
// 1. 每个元素可任意加减 value，等价于它可以变成同余类 r = ((x % value) + value) % value 中的任意非负整数 r, r + value, r + 2 * value, ...。
// 2. 用计数数组 cnt 统计每个余数 r ∈ [0, value - 1] 出现的次数。
// 3. 从 i = 0 开始依次尝试构造非负整数 i：若 cnt[i % value] == 0，说明无法构造出 i，直接返回 i；否则消耗一次该余数并继续。
//
// 【图示推演】
// 示例: nums = [1, -10, 7, 13, 6, 8], value = 5
// 各数模 5 的非负余数: 1, 0, 2, 3, 1, 3 -> cnt = [1, 2, 1, 2, 0]
// i=0: cnt[0]=1->0 | i=1: cnt[1]=2->1 | i=2: cnt[2]=1->0 | i=3: cnt[3]=2->1
// i=4: cnt[4]=0，无法构造 4，返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(value)。
// ============================================================================

/**
 * @param {number[]} nums
 * @param {number} value
 * @return {number}
 */
var findSmallestInteger = function (nums, value) {
    // 记录每个模 value 余数的可用次数
    const cnt = Array(value).fill(0);
    for (const x of nums) {
        // 规范化负数取模结果并累加计数
        ++cnt[((x % value) + value) % value];
    }
    for (let i = 0; ; ++i) {
        // 当前余数耗尽时返回 i
        if (cnt[i % value]-- === 0) {
            return i;
        }
    }
};
