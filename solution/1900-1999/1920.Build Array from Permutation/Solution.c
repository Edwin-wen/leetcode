// clang-format off
// ============================================================================
// 1920. 基于排列构建数组 - 方法一：直接模拟
//
// 【算法思路】
// 题目给定的 nums 是 0 到 n-1 的一个排列，因此每个元素 nums[i] 都是合法的数组下标。
// 直接开辟长度为 n 的结果数组 ans，遍历每个下标 i，按定义令 ans[i] = nums[nums[i]] 即可。
//
// 【图示推演】
// 以 nums = [0, 2, 1, 5, 3, 4] 为例：
//   i=0: nums[nums[0]] = nums[0] = 0
//   i=1: nums[nums[1]] = nums[2] = 1
//   i=2: nums[nums[2]] = nums[1] = 2
//   i=3: nums[nums[3]] = nums[5] = 4  ...  最终 ans = [0, 1, 2, 4, 5, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组 nums 的长度，单次遍历完成映射。
// 空间复杂度：O(1)，不计返回值所占用的 O(n) 空间。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* buildArray(int* nums, int numsSize, int* returnSize) {
    // 分配长度为 numsSize 的结果数组
    int* ans = malloc(sizeof(int) * numsSize);
    for (int i = 0; i < numsSize; i++) {
        // 按题意以 nums[i] 作为下标完成二次索引映射
        ans[i] = nums[nums[i]];
    }
    *returnSize = numsSize;
    return ans;
}