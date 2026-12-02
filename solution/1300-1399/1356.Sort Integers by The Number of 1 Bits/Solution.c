// clang-format off
// ============================================================================
// 1356. 根据数字二进制下 1 的数目排序 - 方法一：自定义排序
// 【算法思路】
// 以 (二进制中 1 的个数, 数值本身) 作为双关键字对数组升序排序。
// 部分语言因数值范围 <= 10^4，可将 1 的个数乘以 100000 叠加到原值上原地排序，排序后再对 100000 取模还原。
// 【图示推演】
// arr = [0, 1, 2, 3, 4]
// 1 的个数: 0->0, 1->1, 2->1, 3->2, 4->1
// 双关键字排序: (0,0), (1,1), (1,2), (1,4), (2,3) => [0, 1, 2, 4, 3]
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)（排序栈空间），其中 n 为数组长度。
//
// 【语言实现说明】
// 使用 Brian Kernighan 算法统计二进制 1 的个数，并通过 qsort 自定义比较函数排序。
// ============================================================================
// clang-format on

static int bitCount(int x) {
    int cnt = 0;
    while (x) {
        // Brian Kernighan 技巧：每次消去最低位的 1
        x &= (x - 1);
        ++cnt;
    }
    return cnt;
}

static int cmp(const void* a, const void* b) {
    int x = *(const int*) a;
    int y = *(const int*) b;

    int cx = bitCount(x);
    int cy = bitCount(y);

    // 优先按二进制 1 的个数升序，相同时按数值升序
    if (cx != cy) {
        return cx - cy;
    }
    return x - y;
}

/**
 * Note: The returned array must be malloced, assume caller calls free().
 */
int* sortByBits(int* arr, int arrSize, int* returnSize) {
    *returnSize = arrSize;

    int* res = (int*) malloc(sizeof(int) * arrSize);
    if (!res) {
        return NULL;
    }

    for (int i = 0; i < arrSize; ++i) {
        res[i] = arr[i];
    }

    // 调用标准库 qsort 按双关键字排序
    qsort(res, arrSize, sizeof(int), cmp);

    return res;
}
