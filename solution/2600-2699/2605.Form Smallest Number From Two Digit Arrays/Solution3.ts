// ============================================================================
// 2605. 从两个数字数组里生成最小数字 - 方法三：位运算
// 【题目描述】
// 给你两个只包含 1 到 9 之间数字的数组 nums1 和 nums2 ，每个数组中的元素 互不相同 ，请你返回 最小 的数字，两个数组都 至少 包含这个数字的某个数位。
//
// 示例 1：
//
// 输入：nums1 = [4,1,3], nums2 = [5,7]
// 输出：15
// 解释：数字 15 的数位 1 在 nums1 中出现，数位 5 在 nums2 中出现。15 是我们能得到的最小数字。
//
// 示例 2：
//
// 输入：nums1 = [3,5,2,6], nums2 = [3,1,7]
// 输出：3
// 解释：数字 3 的数位 3 在两个数组中都出现了。
//
// 提示：
//
// - 1 <= nums1.length, nums2.length <= 9
//
// - 1 <= nums1[i], nums2[i] <= 9
//
// - 每个数组中，元素 互不相同 。
//
// 【算法思路】
// 数字范围仅为 1~9，可用两个整型位掩码 mask1、mask2 的第 x 位分别表示数字 x 是否在对应数组中出现。
// 若按位与 mask = mask1 & mask2 非 0，说明存在公共数字，其最低位 1 对应的位置（尾随零个数）即为最小公共一位数。
// 否则分别取 mask1 和 mask2 的最低位 1 位置 a、b（即两数组最小值），返回 min(10*a + b, 10*b + a)。
// 【图示推演】
// nums1 = [4, 1, 3] -> mask1 = 0b00011010 (位 1,3,4)
// nums2 = [5, 7]    -> mask2 = 0b10100000 (位 5,7)
//   mask1 & mask2 = 0 (无公共数字)
//   ctz(mask1) = 1, ctz(mask2) = 5 -> min(15, 51) = 15
// 【复杂度分析】
// 时间复杂度：O(m + n)。
// 空间复杂度：O(1)。
// ============================================================================

function minNumber(nums1: number[], nums2: number[]): number {
    let mask1: number = 0;
    let mask2: number = 0;
    for (const x of nums1) {
        // 用位掩码记录 nums1 与 nums2 中出现的数字
        mask1 |= 1 << x;
    }
    for (const x of nums2) {
        mask2 |= 1 << x;
    }
    const mask = mask1 & mask2;
    // 交集非空时返回最低位 1 的位置（尾随零个数）
    if (mask !== 0) {
        return numberOfTrailingZeros(mask);
    }
    const a = numberOfTrailingZeros(mask1);
    const b = numberOfTrailingZeros(mask2);
    return Math.min(a * 10 + b, b * 10 + a);
}

function numberOfTrailingZeros(i: number): number {
    let y = 0;
    if (i === 0) {
        return 32;
    }
    let n = 31;
    // 通过二分移位手写计算 32 位整数的尾随零个数
    y = i << 16;
    if (y != 0) {
        n = n - 16;
        i = y;
    }
    y = i << 8;
    if (y != 0) {
        n = n - 8;
        i = y;
    }
    y = i << 4;
    if (y != 0) {
        n = n - 4;
        i = y;
    }
    y = i << 2;
    if (y != 0) {
        n = n - 2;
        i = y;
    }
    return n - ((i << 1) >>> 31);
}
