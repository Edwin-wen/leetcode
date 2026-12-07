// ============================================================================
// 3430. 最多 K 个元素的子数组的最值之和 - 方法一：单调栈（贡献计数）
//
// 【题目描述】
// 给你一个整数数组 nums 和一个 正 整数 k 。 返回 最多 有 k 个元素的所有子数组的 最大 和 最小 元素之和。
//
// 子数组 是数组中的一个连续、非空 的元素序列。
//
// 示例 1：
//
// 输入：nums = [1,2,3], k = 2
//
// 输出：20
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [2] |
// | 2 |
// | 2 |
// | 4 |
//
// | [3] |
// | 3 |
// | 3 |
// | 6 |
//
// | [1, 2] |
// | 1 |
// | 2 |
// | 3 |
//
// | [2, 3] |
// | 2 |
// | 3 |
// | 5 |
//
// | 总和 |
// | |
// | |
// | 20 |
//
// 输出为 20 。
//
// 示例 2：
//
// 输入：nums = [1,-3,1], k = 2
//
// 输出：-6
//
// 解释：
//
// 最多 2 个元素的 nums 的子数组：
//
// | 子数组 |
// | 最小 |
// | 最大 |
// | 和 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [-3] |
// | -3 |
// | -3 |
// | -6 |
//
// | [1] |
// | 1 |
// | 1 |
// | 2 |
//
// | [1, -3] |
// | -3 |
// | 1 |
// | -2 |
//
// | [-3, 1] |
// | -3 |
// | 1 |
// | -2 |
//
// | 总和 |
// | |
// | |
// | -6 |
//
// 输出为 -6 。
//
// 提示：
//
// - 1 <= nums.length <= 80000
//
// - 1 <= k <= nums.length
//
// - -10^6 <= nums[i] <= 10^6
//
// 【算法思路】
// 枚举子数组右端点 endIdx，维护所有以 endIdx 结尾且长度不超过 k 的合法子数组的最大值之和 windowMaxSum 与最小值之和 windowMinSum。
// 用两个双端队列 maxStack、minStack 分别存三元组 (idx, val, shares)，记录元素在当前窗口内作为最值的贡献次数。
// 窗口左边界 startIdx 右移时，先扣减队首元素的 1 次贡献并在其越界时出队；再按单调性从队尾合并被新元素覆盖的旧段，同步更新 windowMaxSum / windowMinSum，最后累加两者之和。
//
// 【图示推演】
// 示例: nums = [1, 2, 3], k = 2
//   end=0(1): maxStack=[(0,1,1)] maxSum=1, minStack=[(0,1,1)] minSum=1 -> total=2
//   end=1(2): 2覆盖1的max -> maxStack=[(1,2,2)] maxSum=4; minSum=1+2=3 -> total=9
//   end=2(3): start=1滑出0，再合并2 -> maxSum=6, minSum=5 -> total=20
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素至多入队和出队各一次。
// 空间复杂度：O(k)，两个双端队列长度均不超过 k。
//
// 【语言实现说明】
// JavaScript 版本采用单调栈预处理每个元素作为最小值/最大值时的左右边界 prev[i] 与 next[i]，再按长度 <= k 的约束分段用等差数列公式直接计算每个元素的总贡献次数。
// ============================================================================

/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number}
 */
var minMaxSubarraySum = function (nums, k) {
    const computeSum = (nums, k, isMin) => {
        const n = nums.length;
        const prev = Array(n).fill(-1);
        const next = Array(n).fill(n);
        let stk = [];

        if (isMin) {
            // 单调栈求每个元素作为最值时的左边界 prev[i] 与右边界 next[i]
            for (let i = 0; i < n; i++) {
                while (stk.length > 0 && nums[stk[stk.length - 1]] >= nums[i]) {
                    stk.pop();
                }
                prev[i] = stk.length > 0 ? stk[stk.length - 1] : -1;
                stk.push(i);
            }
            stk = [];
            for (let i = n - 1; i >= 0; i--) {
                while (stk.length > 0 && nums[stk[stk.length - 1]] > nums[i]) {
                    stk.pop();
                }
                next[i] = stk.length > 0 ? stk[stk.length - 1] : n;
                stk.push(i);
            }
        } else {
            for (let i = 0; i < n; i++) {
                while (stk.length > 0 && nums[stk[stk.length - 1]] <= nums[i]) {
                    stk.pop();
                }
                prev[i] = stk.length > 0 ? stk[stk.length - 1] : -1;
                stk.push(i);
            }
            stk = [];
            for (let i = n - 1; i >= 0; i--) {
                while (stk.length > 0 && nums[stk[stk.length - 1]] < nums[i]) {
                    stk.pop();
                }
                next[i] = stk.length > 0 ? stk[stk.length - 1] : n;
                stk.push(i);
            }
        }

        let totalSum = 0;
        for (let i = 0; i < n; i++) {
            const left = prev[i];
            const right = next[i];
            const a = left + 1;
            const b = i;
            const c = i;
            const d = right - 1;

            let start1 = Math.max(a, i - k + 1);
            let endCandidate1 = d - k + 1;
            let upper1 = Math.min(b, endCandidate1);

            let sum1 = 0;
            // 前半段左端点受长度上限 k 制约，用等差数列求和计算合法子数组数
            if (upper1 >= start1) {
                const termCount = upper1 - start1 + 1;
                const first = start1;
                const last = upper1;
                const indexSum = (last * (last + 1)) / 2 - ((first - 1) * first) / 2;
                const constantSum = (k - i) * termCount;
                sum1 = indexSum + constantSum;
            }

            let start2 = upper1 + 1;
            let end2 = b;
            start2 = Math.max(start2, a);
            end2 = Math.min(end2, b);

            let sum2 = 0;
            // 后半段左端点不受 k 制约，每个左端点均对应 d - i + 1 个合法右端点
            if (start2 <= end2) {
                const count = end2 - start2 + 1;
                const term = d - i + 1;
                sum2 = term * count;
            }

            totalSum += nums[i] * (sum1 + sum2);
        }

        return totalSum;
    };

    const minSum = computeSum(nums, k, true);
    const maxSum = computeSum(nums, k, false);
    return minSum + maxSum;
};
