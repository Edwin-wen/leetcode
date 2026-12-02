// ============================================================================
// 2134. 最少交换次数来组合所有的 1 II - 方法二：前缀和
// 【算法思路】
// 在环形数组中将所有 1 聚拢成一段连续区间，与将所有 0 聚拢成一段连续区间互为补集：若最终的 1 跨过数组首尾，则等价于 0 聚拢在数组中间的一段非环形区间内。
// 因此无需取模模拟环形，只需分别对 x = 0 和 x = 1 构造前缀和数组，枚举非环形数组中长度为 count(x) 的窗口求最少交换次数，取两者较小值即可。
// 【图示推演】
// 以 nums = [1, 1, 0, 0, 1] 为例：
//   x = 1 (长度 3): 线性窗口最多含 2 个 1 -> 需交换 1 次
//   x = 0 (长度 2): 线性窗口 [0, 0] 含 2 个 0 -> 需交换 0 次
//   取 min(1, 0) = 0
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
// ============================================================================

function minSwaps(nums: number[]): number {
    const n = nums.length;

    const getMin = (x: 0 | 1) => {
        const prefixSum = Array(n + 1).fill(0);
        for (let i = 1; i <= n; i++) {
            // 构建值为 x 的元素个数前缀和数组
            prefixSum[i] = prefixSum[i - 1] + (nums[i - 1] === x);
        }

        const length = prefixSum[n];
        let ans = Number.POSITIVE_INFINITY;
        for (let l = 0, r = length; r <= n; l++, r++) {
            const min = length - (prefixSum[r] - prefixSum[l]);
            // 计算长度为 length 的窗口内非 x 元素个数（即交换次数）
            ans = Math.min(ans, min);
        }

        return ans;
    };

    // 分别求聚拢 0 与聚拢 1 的线性最小交换次数，取较小值
    return Math.min(getMin(0), getMin(1));
}
