// clang-format off
// ============================================================================
// 2574. 左右元素和的差值 - 方法一：前缀和
//
// 【算法思路】
// 用两个滚动变量 l 与 r 分别动态维护当前下标左侧元素之和与右侧元素之和，无需额外开辟左右前缀和数组。
// 初始时 l = 0，r = sum(nums)。从左到右遍历每个元素 x：
//   1) 先执行 r -= x，此时 l 与 r 恰好是当前下标的左侧和与右侧和；
//   2) 记录 |l - r| 到答案数组；
//   3) 再执行 l += x，为下一个下标做准备。
//
// 【图示推演】
// 以 nums = [10, 4, 8, 3] 为例，初始 l = 0, r = 25：
//   x=10: r=15 -> |0-15|=15  -> l=10
//   x=4:  r=11 -> |10-11|=1  -> l=14
//   x=8:  r=3  -> |14-3|=11  -> l=22
//   x=3:  r=0  -> |22-0|=22  -> l=25 -> 返回 [15, 1, 11, 22]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，仅需两遍线性扫描。
// 空间复杂度：O(1)，不计返回数组仅使用常数额外空间。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* leftRightDifference(int* nums, int numsSize, int* returnSize) {
    *returnSize = numsSize;
    int* ans = (int*) malloc(sizeof(int) * numsSize);

    int l = 0, r = 0;
    for (int i = 0; i < numsSize; ++i) {
        // 先计算数组总和作为初始右侧和 r
        r += nums[i];
    }

    for (int i = 0; i < numsSize; ++i) {
        // 先从右侧和扣除当前元素，得到严格的右侧元素和
        r -= nums[i];
        // 计算左右元素和之差的绝对值，随后将当前元素并入左侧和
        ans[i] = abs(l - r);
        l += nums[i];
    }

    return ans;
}
