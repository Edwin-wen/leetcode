// clang-format off
// ============================================================================
// 2363. 合并相似的物品 - 方法一：哈希表或数组
//
// 【算法思路】
// 物品价值范围不超过 1000，可用定长计数数组 cnt（或哈希表）分别遍历 items1 和 items2，将相同价值 value 对应的重量 weight 累加到 cnt[value]。
// 最后从小到大枚举所有价值，将重量大于 0 的 [value, cnt[value]] 依次加入结果数组，自然满足按价值升序排列的要求。
//
// 【图示推演】
// 示例：items1 = [[1,1], [4,5], [3,8]], items2 = [[3,1], [1,5]]
// 1. 累加 items1：cnt[1]=1, cnt[3]=8, cnt[4]=5
// 2. 累加 items2：cnt[1]=6, cnt[3]=9, cnt[4]=5
// 3. 按价值升序收集非零项：[[1,6], [3,9], [4,5]]
//
// 【复杂度分析】
// 时间复杂度：O(n + m + C)（数组计数）或 O((n + m) log(n + m))（哈希表排序），其中 C = 1000 为最大价值。
// 空间复杂度：O(C) 或 O(n + m)。
// ============================================================================
// clang-format on

/**
 * Return an array of arrays of size *returnSize.
 * The sizes of the arrays are returned as *returnColumnSizes array.
 * Note: Both returned array and *columnSizes array must be malloced, assume caller calls free().
 */
int** mergeSimilarItems(int** items1, int items1Size, int* items1ColSize, int** items2, int items2Size,
    int* items2ColSize, int* returnSize, int** returnColumnSizes) {
    int count[1001] = {0};
    for (int i = 0; i < items1Size; i++) {
        // 累加 items1 中各价值对应的重量
        count[items1[i][0]] += items1[i][1];
    }
    for (int i = 0; i < items2Size; i++) {
        // 累加 items2 中各价值对应的重量
        count[items2[i][0]] += items2[i][1];
    }
    int** ans = malloc(sizeof(int*) * (items1Size + items2Size));
    *returnColumnSizes = malloc(sizeof(int) * (items1Size + items2Size));
    int size = 0;
    for (int i = 0; i < 1001; i++) {
        // 按价值升序收集总重量非零的物品
        if (count[i]) {
            ans[size] = malloc(sizeof(int) * 2);
            ans[size][0] = i;
            ans[size][1] = count[i];
            (*returnColumnSizes)[size] = 2;
            size++;
        }
    }
    *returnSize = size;
    return ans;
}