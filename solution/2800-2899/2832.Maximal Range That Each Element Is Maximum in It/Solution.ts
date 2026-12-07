// ============================================================================
// 2832. 每个元素为最大值的最大范围 - 方法一：单调栈
//
// 【算法思路】
// 元素 nums[i] 作为子数组最大值的最长范围，取决于其左右两侧第一个严格大于它的元素位置。
// 用单调递减栈从左到右扫描，求出每个元素左侧第一个更大元素的下标 left[i]（不存在则为 -1）；
// 再从右到左扫描，求出右侧第一个更大元素的下标 right[i]（不存在则为 n）。
// 最终 nums[i] 对应的最大范围长度为 right[i] - left[i] - 1。
//
// 【图示推演】
// 以 nums = [1, 5, 4, 3, 6] 为例：
//   left  = [-1, -1, 1, 2, -1]（左侧首个更大元素下标）
//   right = [ 1,  4, 4, 4,  5]（右侧首个更大元素下标）
//   ans[i] = right[i] - left[i] - 1 => [1, 4, 2, 1, 5]
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个元素最多入栈、出栈各两次。
// 空间复杂度：O(n)，用于存储 left、right 数组及单调栈。
// ============================================================================

function maximumLengthOfRanges(nums: number[]): number[] {
    const n = nums.length;
    const left: number[] = Array(n).fill(-1);
    const right: number[] = Array(n).fill(n);
    const stk: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 维护单调递减栈，弹出不大于 nums[i] 的元素
        while (stk.length && nums[stk.at(-1)] <= nums[i]) {
            stk.pop();
        }
        if (stk.length) {
            left[i] = stk.at(-1);
        }
        stk.push(i);
    }
    stk.length = 0;
    for (let i = n - 1; i >= 0; --i) {
        // 反向扫描求右侧第一个严格大于 nums[i] 的下标
        while (stk.length && nums[stk.at(-1)] <= nums[i]) {
            stk.pop();
        }
        if (stk.length) {
            right[i] = stk.at(-1);
        }
        stk.push(i);
    }
    // 计算每个元素对应的最大范围长度
    return left.map((l, i) => right[i] - l - 1);
}
