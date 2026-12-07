// clang-format off
// ============================================================================
// 2574. 左右元素和的差值 - 方法一：前缀和
//
// 【题目描述】
// 给你一个下标从 0 开始的长度为 n 的整数数组 nums。
//
// 定义两个数组 leftSum 和 rightSum，其中：
//
// - leftSum[i] 是数组 nums 中下标 i 左侧元素之和。如果不存在对应的元素，leftSum[i] = 0 。
//
// - rightSum[i] 是数组 nums 中下标 i 右侧元素之和。如果不存在对应的元素，rightSum[i] = 0 。
//
// 返回长度为 n 数组 answer，其中 answer[i] = |leftSum[i] - rightSum[i]|。
//
// 示例 1：
//
// 输入：nums = [10,4,8,3]
// 输出：[15,1,11,22]
// 解释：数组 leftSum 为 [0,10,14,22] 且数组 rightSum 为 [15,11,3,0] 。
// 数组 answer 为 [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22] 。
//
// 示例 2：
//
// 输入：nums = [1]
// 输出：[0]
// 解释：数组 leftSum 为 [0] 且数组 rightSum 为 [0] 。
// 数组 answer 为 [|0 - 0|] = [0] 。
//
// 提示：
//
// - 1 <= nums.length <= 1000
//
// - 1 <= nums[i] <= 10^5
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
