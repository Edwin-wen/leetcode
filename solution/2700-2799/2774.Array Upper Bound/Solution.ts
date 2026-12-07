// ============================================================================
// 2774. 数组的上界 - 方法一：二分查找
// 【算法思路】
// 1. 数组升序排列，采用左闭右开区间 [left, right) 二分查找第一个严格大于 target 的元素下标。
// 2. 循环结束时 left 指向首个 > target 的位置，其前一位 left - 1 即为 <= target 的最右位置。
// 3. 若 left > 0 且 this[left - 1] == target，返回 left - 1；否则说明目标不存在，返回 -1。
// 【图示推演】
// 例: nums = [3, 4, 6, 6, 6, 6, 7], target = 6
// 初始 [0, 7) -> mid=3(6<=6) -> [4, 7) -> mid=5(6<=6) -> [6, 7) -> mid=6(7>6) -> [6, 6)
// 检查 left - 1 = 5: nums[5] == 6 -> 返回 5
// 【复杂度分析】
// 时间复杂度：O(log n)；空间复杂度：O(1)，其中 n 为数组长度。
// ============================================================================

declare global {
    interface Array<T> {
        upperBound(target: number): number;
    }
}

Array.prototype.upperBound = function (target: number) {
    let left = 0;
    let right = this.length;
    // 在左闭右开区间 [left, right) 中二分首个严格大于 target 的位置
    while (left < right) {
        const mid = (left + right) >> 1;
        // 中点值大于 target 时收缩右边界，否则向右推进左边界
        if (this[mid] > target) {
            right = mid;
        } else {
            left = mid + 1;
        }
    }
    // 校验首个大于 target 位置的前一位是否恰好等于 target
    return left > 0 && this[left - 1] == target ? left - 1 : -1;
};

// [3,4,5].upperBound(5); // 2
// [1,4,5].upperBound(2); // -1
// [3,4,6,6,6,6,7].upperBound(6) // 5
