// clang-format off
// ============================================================================
// 1502. 判断能否形成等差数列 - 方法一：排序 + 遍历
// 【算法思路】
// 若数组能重排成等差数列，则排序后必为公差恒定的单调数列。
// 对数组升序排序后取首两项差值 d = arr[1] - arr[0]，依次检查后续每对相邻元素之差是否均等于 d。
// 【图示推演】
// arr = [3, 5, 1]
// 排序后 -> [1, 3, 5], 公差 d = 3 - 1 = 2
// 检查 i=2: 5 - 3 == 2 -> 全部满足，返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

int cmp(const void* a, const void* b) {
    return *(int*) a - *(int*) b;
}

bool canMakeArithmeticProgression(int* arr, int arrSize) {
    // 对数组升序排序以确定等差数列的唯一顺序
    qsort(arr, arrSize, sizeof(int), cmp);
    int d = arr[1] - arr[0];
    for (int i = 2; i < arrSize; i++) {
        // 若存在相邻差不等于首项公差 d，则无法构成等差数列
        if (arr[i] - arr[i - 1] != d) {
            return 0;
        }
    }
    return 1;
}
