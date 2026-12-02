// clang-format off
// ============================================================================
// 35. 搜索插入位置 - 方法二：二分查找（内置函数）
//
// 【算法思路】
// 插入位置等价于有序数组的下界（lower_bound），即第一个大于等于 target 的元素下标（若所有元素均小于 target 则返回数组长度 n）。
// 直接调用语言标准库提供的二分查找接口即可在 O(log n) 时间内定位该下标。
//
// 【图示推演】
// nums = [1, 3, 5, 6] (下标 0, 1, 2, 3)
//   target = 5 -> lower_bound 返回索引 2
//   target = 2 -> lower_bound 返回首个 >= 2 的索引 1
//   target = 7 -> 所有元素均 < 7，返回末尾索引 4
//
// 【复杂度分析】
// 时间复杂度：O(log n)，标准库二分查找耗时对数级。
// 空间复杂度：O(1)，无额外线性空间开销。
// ============================================================================
// clang-format on

class Solution {
    public int searchInsert(int[] nums, int target) {
        // Arrays.binarySearch 未命中时返回 -(插入点) - 1，取 -i - 1 还原插入下标
        int i = Arrays.binarySearch(nums, target);
        return i < 0 ? -i - 1 : i;
    }
}