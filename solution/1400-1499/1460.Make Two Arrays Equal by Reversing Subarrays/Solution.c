// clang-format off
// ============================================================================
// 1460. 通过翻转子数组使两个数组相等 - 方法一：排序
// 【算法思路】
// 任意翻转长度大于等于 2 的子数组等价于相邻元素可任意交换（冒泡排序），因此数组可以实现任意重排。
// 只要 arr 与 target 包含完全相同的元素（即排序后完全一致），就一定能通过若干次翻转使其相等。
// 【图示推演】
// target = [1, 2, 3, 4], arr = [2, 4, 1, 3]
// sort(target) -> [1, 2, 3, 4]
// sort(arr)    -> [1, 2, 3, 4]
// 两数组逐位相等 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(log n)，其中 n 为数组长度。
// ============================================================================
// clang-format on

int compare(const void* a, const void* b) {
    return (*(int*) a - *(int*) b);
}

bool canBeEqual(int* target, int targetSize, int* arr, int arrSize) {
    // 对两个数组分别排序，以便逐位比较元素集合
    qsort(target, targetSize, sizeof(int), compare);
    qsort(arr, arrSize, sizeof(int), compare);
    for (int i = 0; i < targetSize; ++i) {
        if (target[i] != arr[i]) {
            // 发现排序后对应位置元素不同，无法通过翻转变成相等
            return false;
        }
    }
    return true;
}