// ============================================================================
// 56. 合并区间 - 方法一：排序 + 一次遍历
//
// 【算法思路】
// 将所有区间按左端点升序排序后，可能发生重叠的区间必然相邻，后续区间的起点不会再折返覆盖前面已闭合的区间。
// 用 [st, ed] 维护当前正在合并的活动区间：若下一个区间起点 s > ed，说明与当前区间断开，将 [st, ed] 写入答案并开启新区间；否则说明重叠，将右端点扩张为 max(ed, e)。遍历结束后补写最后一段 [st, ed]。
//
// 【图示推演】
// 以 intervals = [[1,3], [2,6], [8,10], [15,18]] 为例：
// 排序后：[1,3], [2,6], [8,10], [15,18]；初始活动区间 [st, ed] = [1, 3]
// 读入 [2,6]: 2 <= ed(3) 重叠 -> ed = max(3, 6) = 6 -> 活动区间变为 [1, 6]
// 读入 [8,10]: 8 > ed(6) 断开 -> 写入 [1,6]，重置 [st, ed] = [8, 10]
// 读入 [15,18]: 15 > ed(10) 断开 -> 写入 [8,10]，重置 [15, 18] -> 收尾写入 [15,18]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：排序耗时 O(n log n)，线性扫描合并耗时 O(n)。
// 空间复杂度 O(log n)：排序所需的递归栈空间（不含返回值）。
//
// 【语言实现说明】
// Kotlin 实现采用按组吞并写法：内层循环连续吸收所有与 [left, right] 相交的区间后一次性入队。
// ============================================================================

class Solution {
    fun merge(intervals: Array<IntArray>): Array<IntArray> {
        // 按左端点升序排序
        intervals.sortBy { it[0] }
        val result = mutableListOf<IntArray>()
        val n = intervals.size
        var i = 0
        while (i < n) {
            val left = intervals[i][0]
            var right = intervals[i][1]
            while (true) {
                i++
                // 若后续区间左端落在 [left, right] 内则吞并并扩张右端点
                if (i < n && right >= intervals[i][0]) {
                    right = maxOf(right, intervals[i][1])
                } else {
                    // 当前组合并完毕，一次性写入结果列表并跳出内层循环
                    result.add(intArrayOf(left, right))
                    break
                }
            }
        }
        return result.toTypedArray()
    }
}
