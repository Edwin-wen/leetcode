// clang-format off
// ============================================================================
// 1313. 解压缩编码列表 - 方法一：模拟
// 【算法思路】
// 按行程长度编码（RLE）规则，以步长 2 遍历数组 nums，每次取出成对的 (freq, val) = (nums[2i], nums[2i+1])。
// 将 val 重复追加 freq 次到结果数组中，遍历结束即得到完整的解压列表。
// 【图示推演】
// 示例：nums = [1, 2, 3, 4]
// 第 0 对: (freq=1, val=2) -> 生成 [2]
// 第 1 对: (freq=3, val=4) -> 生成 [4, 4, 4]
// 依次拼接结果: [2, 4, 4, 4]
// 【复杂度分析】
// 时间复杂度：O(n + L)，其中 n 为 nums 长度，L 为所有 freq 之和（即输出数组长度）。
// 空间复杂度：O(1)，不计返回结果数组所占空间。
//
// 【语言实现说明】
// C 语言实现先遍历一次累加所有 freq 确定结果长度，再一次性 malloc 分配精确大小的返回数组并填充。
// ============================================================================
// clang-format on

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* decompressRLElist(int* nums, int numsSize, int* returnSize) {
    int n = 0;
    for (int i = 0; i < numsSize; i += 2) {
        // 先统计解压后的总长度，以便一次性分配内存
        n += nums[i];
    }
    // 按精确长度分配结果数组
    int* ans = (int*) malloc(n * sizeof(int));
    *returnSize = n;
    int k = 0;
    for (int i = 0; i < numsSize; i += 2) {
        int freq = nums[i];
        int val = nums[i + 1];
        for (int j = 0; j < freq; j++) {
            ans[k++] = val;
        // 将当前 val 重复写入 freq 次
        }
    }
    return ans;
}
