// ============================================================================
// 1608. 特殊数组的特征值 - 方法二：排序 + 二分查找
// 【算法思路】
// 先将 nums 按升序排序，使得大于等于 x 的元素全部集中在数组右侧。
// 枚举候选特征值 x ∈ [1, n]，通过二分查找定位第一个 >= x 的元素下标 idx，则大于等于 x 的元素个数为 cnt = n - idx；若 cnt == x 则返回 x，否则返回 -1。
// 【图示推演】
// 以 nums = [0, 4, 3, 0, 4] 为例，排序后得 [0, 0, 3, 4, 4]（n = 5）：
// x = 1 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 1
// x = 2 -> lower_bound = 2 -> cnt = 5 - 2 = 3 != 2
// x = 3 -> lower_bound = 2 -> cnt = 5 - 2 = 3 == 3 -> 返回 3
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，枚举 x 与二分查找总计 O(n log n)。
// 空间复杂度：O(log n)，排序所需的递归栈空间。
//
// 【语言实现说明】
// 本实现未对数组排序，而是直接对特征值 x 在 [0, n] 上做二分答案：统计 >= mid 的元素个数 count，依据 count 与 mid 的单调关系折半收缩区间，时间复杂度 O(n log n)，空间复杂度 O(1)。
// ============================================================================

function specialArray(nums: number[]): number {
    const n = nums.length;
    let left = 0;
    let right = n + 1;
    // 在 [0, n] 范围内对候选特征值进行二分查找
    while (left < right) {
        const mid = (left + right) >> 1;
        // 统计数组中大于等于 mid 的元素个数
        const count = nums.reduce((r, v) => r + (v >= mid ? 1 : 0), 0);

        if (count === mid) {
            return mid;
        }

        // count > mid 时特征值必在右半区，否则在左半区
        if (count > mid) {
            left = mid + 1;
        } else {
            right = mid;
        }
    }
    return -1;
}
