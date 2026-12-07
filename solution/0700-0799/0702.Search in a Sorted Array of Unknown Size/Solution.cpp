// clang-format off
// ============================================================================
// 702. 搜索长度未知的有序数组 - 方法一：倍增定界 + 二分查找
//
// 【题目描述】
// 这是一个交互问题。
//
// 您有一个升序整数数组，其长度未知。您没有访问数组的权限，但是可以使用 ArrayReader 接口访问它。你可以调用 ArrayReader.get(i):
//
// -
//
// 返回数组第i^th个索引(0-indexed)处的值(即 secret[i])，或者
//
// -
//
// 如果 i 超出了数组的边界，则返回 2^31 - 1
//
// 你也会得到一个整数 target。
//
// 如果存在secret[k] == target，请返回索引 k 的值；否则返回 -1
//
// 你必须写一个时间复杂度为 O(log n) 的算法。
//
// 示例 1：
//
// 输入: secret = [-1,0,3,5,9,12], target = 9
// 输出: 4
// 解释: 9 存在在 nums 中，下标为 4
//
// 示例 2：
//
// 输入: secret = [-1,0,3,5,9,12], target = 2
// 输出: -1
// 解释: 2 不在数组中所以返回 -1
//
// 提示：
//
// - 1 <= secret.length <= 10^4
//
// - -10^4 <= secret[i], target <= 10^4
//
// - secret 严格递增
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