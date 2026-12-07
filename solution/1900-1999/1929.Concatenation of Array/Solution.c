// clang-format off
// ============================================================================
// 1929. 数组串联 - 方法一：直接模拟
//
// 【题目描述】
// 给你一个长度为 n 的整数数组 nums 。请你构建一个长度为 2n 的答案数组 ans ，数组下标 从 0 开始计数 ，对于所有 0 的 i ，满足下述所有要求：
//
// - ans[i] == nums[i]
//
// - ans[i + n] == nums[i]
//
// 具体而言，ans 由两个 nums 数组 串联 形成。
//
// 返回数组 ans 。
//
// 示例 1：
//
// 输入：nums = [1,2,1]
// 输出：[1,2,1,1,2,1]
// 解释：数组 ans 按下述方式形成：
// - ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
// - ans = [1,2,1,1,2,1]
//
// 示例 2：
//
// 输入：nums = [1,3,2,1]
// 输出：[1,3,2,1,1,3,2,1]
// 解释：数组 ans 按下述方式形成：
// - ans = [nums[0],nums[1],nums[2],nums[3],nums[0],nums[1],nums[2],nums[3]]
// - ans = [1,3,2,1,1,3,2,1]
//
// 提示：
//
// - n == nums.length
//
// - 1
//
// - 1
//
// 【算法思路】
// 题目要求构建长度为 2n 的数组 ans，使得 ans[i] == ans[i + n] == nums[i]。
// 直接将原数组 nums 首尾拼接两次，或分配长度为 2n 的数组并在同一趟遍历中同时填入 i 与 i + n 位置即可。
//
// 【图示推演】
// 以 nums = [1, 2, 1] 为例（n = 3）：
//   前半段 [0..2]：[1, 2, 1]
//   后半段 [3..5]：[1, 2, 1]
//   串联结果 ans = [1, 2, 1, 1, 2, 1]。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度。
// 空间复杂度：O(n)，用于存储长度为 2n 的返回数组（若不计返回值则为 O(1)）。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* getConcatenation(int* nums, int numsSize, int* returnSize) {
    // 分配长度为 2 * numsSize 的结果数组
    int* ans = malloc(sizeof(int) * numsSize * 2);
    for (int i = 0; i < numsSize; i++) {
        // 一次遍历同时填充前半段与后半段对应位置
        ans[i] = ans[i + numsSize] = nums[i];
    }
    *returnSize = numsSize * 2;
    return ans;
}