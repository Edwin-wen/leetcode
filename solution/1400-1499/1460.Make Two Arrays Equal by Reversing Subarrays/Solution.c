// clang-format off
// ============================================================================
// 1460. 通过翻转子数组使两个数组相等 - 方法一：排序
// 【题目描述】
// 给你两个长度相同的整数数组 target 和 arr 。每一步中，你可以选择 arr 的任意 非空子数组 并将它翻转。你可以执行此过程任意次。
//
// 如果你能让 arr 变得与 target 相同，返回 True；否则，返回 False 。
//
// 示例 1：
//
// 输入：target = [1,2,3,4], arr = [2,4,1,3]
// 输出：true
// 解释：你可以按照如下步骤使 arr 变成 target：
// 1- 翻转子数组 [2,4,1] ，arr 变成 [1,4,2,3]
// 2- 翻转子数组 [4,2] ，arr 变成 [1,2,4,3]
// 3- 翻转子数组 [4,3] ，arr 变成 [1,2,3,4]
// 上述方法并不是唯一的，还存在多种将 arr 变成 target 的方法。
//
// 示例 2：
//
// 输入：target = [7], arr = [7]
// 输出：true
// 解释：arr 不需要做任何翻转已经与 target 相等。
//
// 示例 3：
//
// 输入：target = [3,7,9], arr = [3,7,11]
// 输出：false
// 解释：arr 没有数字 9 ，所以无论如何也无法变成 target 。
//
// 提示：
//
// - target.length == arr.length
//
// - 1 <= target.length <= 1000
//
// - 1 <= target[i] <= 1000
//
// - 1 <= arr[i] <= 1000
//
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