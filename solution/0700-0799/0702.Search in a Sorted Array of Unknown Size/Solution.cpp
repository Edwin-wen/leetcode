// clang-format off
// ============================================================================
// 702. 搜索长度未知的有序数组 - 方法一：倍增定界 + 二分查找
//
// 【算法思路】
// 数组严格递增但长度未知，只能通过 reader.get(i) 访问（越界会返回大于所有有效元素的 2^31 - 1）。
// 算法分为两步：
// 1) 倍增确定搜索上界：令右边界 r = 1，只要 reader.get(r) < target，就令 r <<= 1 成倍扩大；循环终止时必然满足 reader.get(r) >= target，且上一次的位置 r >> 1 仍小于 target（或 r=1 对应左端 0），从而将目标值精准框定在区间 [r >> 1, r] 内；
// 2) 在有限有序区间 [l, r] 内执行标准二分查找，查找第一个 >= target 的下标 l，最后验证 reader.get(l) == target 即可。
//
// 【图示推演】
// 示例：secret = [-1, 0, 3, 5, 9, 12], target = 9
// 1) 倍增定界：
//    r=1: get(1)=0 < 9 -> r=2
//    r=2: get(2)=3 < 9 -> r=4
//    r=4: get(4)=9 >= 9 停止！左界 l = 4 >> 1 = 2
// 2) 在 [2, 4] 内二分：
//    mid=3: get(3)=5 < 9 -> l=4
//    l==r==4 结束，get(4)==9 -> 返回 4
//
// 【复杂度分析】
// - 时间复杂度：O(log M)，其中 M 为 target 所在位置（或首个大于等于 target 的位置），倍增与二分各需 O(log M) 次查询。
// - 空间复杂度：O(1)，只使用常数个边界变量。
// ============================================================================
// clang-format on

/**
 * // This is the ArrayReader's API interface.
 * // You should not implement it, or speculate about its implementation
 * class ArrayReader {
 *   public:
 *     int get(int index);
 * };
 */

class Solution {
public:
    int search(const ArrayReader& reader, int target) {
        int r = 1;
        // 指数倍增右边界 r，直到对应元素不小于 target（越界哨兵也 >= target）
        while (reader.get(r) < target) {
            r <<= 1;
        }
        // 目标只可能落在 [r/2, r] 区间内，确定左边界 l
        int l = r >> 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            // 在闭区间 [l, r] 上二分查找首个大于等于 target 的位置
            if (reader.get(mid) >= target) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 核对最终位置是否精确等于 target
        return reader.get(l) == target ? l : -1;
    }
};