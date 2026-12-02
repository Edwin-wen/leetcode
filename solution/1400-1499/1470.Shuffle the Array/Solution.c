// clang-format off
// ============================================================================
// 1470. 重新排列数组 - 方法一：模拟
// 【算法思路】
// 原数组前半部分 [0, n-1] 为 x1..xn，后半部分 [n, 2n-1] 为 y1..yn。
// 在 [0, n) 范围内遍历下标 i，每次依次将 nums[i] 和 nums[i + n] 放入结果数组即可完成交错重排。
// 【图示推演】
// nums = [2, 5, 1, 3, 4, 7], n = 3
// i = 0: 取 nums[0]=2, nums[3]=3 -> ans = [2, 3]
// i = 1: 取 nums[1]=5, nums[4]=4 -> ans = [2, 3, 5, 4]
// i = 2: 取 nums[2]=1, nums[5]=7 -> ans = [2, 3, 5, 4, 1, 7]
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)（不计返回数组）。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* shuffle(int* nums, int numsSize, int n, int* returnSize) {
    int* ans = (int*) malloc(sizeof(int) * n * 2);
    for (int i = 0; i < n; i++) {
        // 将前半部分元素 xi 放入偶数下标 2*i
        ans[2 * i] = nums[i];
        // 将后半部分元素 yi 放入奇数下标 2*i + 1
        ans[2 * i + 1] = nums[i + n];
    }
    *returnSize = n * 2;
    return ans;
}
