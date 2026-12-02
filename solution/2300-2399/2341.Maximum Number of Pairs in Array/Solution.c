// clang-format off
// ============================================================================
// 2341. 数组能形成多少数对 - 方法一：计数
// 【算法思路】
// 由于 0 <= nums[i] <= 100，使用长度为 101 的计数数组（或哈希表）统计每个整数的出现次数。
// 出现 v 次的数字最多可组成 floor(v / 2) 个数对，累加所有数字的 floor(v / 2) 得到总数对数 s。
// 每形成一个数对移除 2 个元素，因此最终剩余元素个数为 n - 2 * s，返回 [s, n - 2 * s]。
// 【图示推演】
// nums = [1, 3, 2, 1, 3, 2, 2], n = 7
// 频次: 1->2次(1对), 2->3次(1对), 3->2次(1对)
// 总数对 s = 1 + 1 + 1 = 3, 剩余 = 7 - 3*2 = 1 => 返回 [3, 1]
// 【复杂度分析】
// 时间复杂度：O(n + C)，n 为数组长度，C = 101 为值域大小。
// 空间复杂度：O(C)，计数数组占常数空间。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* numberOfPairs(int* nums, int numsSize, int* returnSize) {
    int count[101] = {0};
    for (int i = 0; i < numsSize; i++) {
        // 统计每个数字在 nums 中的出现次数
        count[nums[i]]++;
    }
    int sum = 0;
    for (int i = 0; i < 101; i++) {
        // 每种数字可组成的数对数为频次右移 1 位（整除 2）
        sum += count[i] >> 1;
    }
    int* ans = malloc(sizeof(int) * 2);
    ans[0] = sum;
    // 剩余数字个数等于总数减去 2 倍数对数
    ans[1] = numsSize - sum * 2;
    *returnSize = 2;
    return ans;
}