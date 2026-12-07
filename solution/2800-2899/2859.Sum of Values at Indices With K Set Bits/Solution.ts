// ============================================================================
// 2859. 计算 K 置位下标对应元素的和 - 方法一：模拟
//
// 【算法思路】
// 直接遍历数组下标 i ∈ [0, n - 1]，统计下标 i 的二进制表示中 1 的个数（置位数）。
// 若置位数恰好等于 k，则将对应元素 nums[i] 累加到答案 ans 中。
//
// 【图示推演】
// 以 nums = [5, 10, 1, 5, 2], k = 1 为例：
//   i=0 (000): 0 个 1 -> 跳过
//   i=1 (001): 1 个 1 -> ans += 10
//   i=2 (010): 1 个 1 -> ans += 1
//   i=3 (011): 2 个 1 -> 跳过；i=4 (100): 1 个 1 -> ans += 2 => 总和 13
//
// 【复杂度分析】
// 时间复杂度：O(n log n)（使用内置 popcount 指令可视为 O(n)）。
// 空间复杂度：O(1)。
// ============================================================================

function sumIndicesWithKSetBits(nums: number[], k: number): number {
    let ans = 0;
    for (let i = 0; i < nums.length; ++i) {
        // 判断下标 i 的置位数是否等于 k
        if (bitCount(i) === k) {
            ans += nums[i];
        }
    }
    return ans;
}

// Brian Kernighan 算法统计二进制中 1 的个数
function bitCount(n: number): number {
    let count = 0;
    while (n) {
        // 每次清除最低位的 1
        n &= n - 1;
        count++;
    }
    return count;
}
