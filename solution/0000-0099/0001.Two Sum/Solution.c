// clang-format off
// ============================================================================
// 1. 两数之和 - 方法一：哈希表
//
// 【题目描述】
// 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target 的那 两个 整数，并返回它们的数组下标。
//
// 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
//
// 你可以按任意顺序返回答案。
//
// 示例 1：
//
// 输入：nums = [2,7,11,15], target = 9
// 输出：[0,1]
// 解释：因为 nums[0] + nums[1] == 9 ，返回 [0, 1] 。
//
// 示例 2：
//
// 输入：nums = [3,2,4], target = 6
// 输出：[1,2]
//
// 示例 3：
//
// 输入：nums = [3,3], target = 6
// 输出：[0,1]
//
// 提示：
//
// - 2 <= nums.length <= 10^4
//
// - -10^9 <= nums[i] <= 10^9
//
// - -10^9 <= target <= 10^9
//
// - 只会存在一个有效答案
//
// 进阶：你可以想出一个时间复杂度小于 O(n^2) 的算法吗？
//
// 【算法思路】
// 若枚举所有数对，时间复杂度为 O(n^2)。利用哈希表将「数值 -> 下标」保存下来，即可把寻找另一半的线性查找降为期望 O(1)。
// 遍历数组 nums，对当前元素 x = nums[i]，先在哈希表中查询补数 y = target - x 是否已经出现；若存在则直接返回两数下标，否则再将 (x, i) 写入哈希表。
// 必须遵循「先查后插」的顺序，避免如 nums = [3, 3], target = 6 时同一元素被重复使用两次。
//
// 【图示推演】
// 示例：nums = [2, 7, 11, 15], target = 9
// i=0: x=2,  y=9-2=7  -> 哈希表 {} 中无 7   -> 插入 {2: 0}
// i=1: x=7,  y=9-7=2  -> 哈希表 {2: 0} 命中 2 -> 返回 [0, 1]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个元素至多查询和插入哈希表各一次，n 为数组长度。
// - 空间复杂度：O(n)，哈希表最多存储 n 个键值对。
//
// 【语言实现说明】
// C 语言标准库无内置哈希表，本实现使用容量为 2 的幂的数组手写开放寻址（线性探测）哈希表。
// ============================================================================
// clang-format on

#include <stdlib.h>

int* twoSum(int* nums, int numsSize, int target, int* returnSize) {
    // 分配容量为 2 的幂（至少 2*numsSize）的开放寻址哈希表以降低冲突率
    int capacity = 1;
    while (capacity < numsSize * 2) capacity <<= 1;
    int* keys = malloc(capacity * sizeof(int));
    int* vals = malloc(capacity * sizeof(int));
    char* used = calloc(capacity, sizeof(char));
    if (!keys || !vals || !used) {
        free(keys);
        free(vals);
        free(used);
        *returnSize = 0;
        return NULL;
    }
    // 先查后插：遍历每个元素，计算目标补数 y = target - x
    for (int i = 0; i < numsSize; ++i) {
        int x = nums[i];
        int y = target - x;
        // 用位与替代取模计算桶位索引（仅在容量为 2 的幂时成立）
        unsigned int h = (unsigned int) y & (capacity - 1);
        // 线性探测查找 y 是否已存入哈希表，命中则返回下标对
        while (used[h]) {
            if (keys[h] == y) {
                int* res = malloc(2 * sizeof(int));
                res[0] = vals[h];
                res[1] = i;
                *returnSize = 2;
                free(keys);
                free(vals);
                free(used);
                return res;
            }
            h = (h + 1) & (capacity - 1);
        }
        // 未命中时，将当前元素 (x, i) 线性探测插入空闲槽位
        unsigned int h2 = (unsigned int) x & (capacity - 1);
        while (used[h2]) h2 = (h2 + 1) & (capacity - 1);
        used[h2] = 1;
        keys[h2] = x;
        vals[h2] = i;
    }
    *returnSize = 0;
    free(keys);
    free(vals);
    free(used);
    return NULL;
}
