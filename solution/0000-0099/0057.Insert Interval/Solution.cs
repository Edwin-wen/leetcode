// ============================================================================
// 57. 插入区间 - 方法一：排序 + 区间合并
//
// 【算法思路】
// 直接把新区间 newInterval 追加到 intervals 末尾，问题即化归为「56. 合并区间」。
// 将所有区间按左端点升序排列后，从左向右线性扫描，用结果列表末尾区间与当前区间比对：不重叠则直接追加，重叠则将末尾右端点更新为二者较大值。
//
// 【图示推演】
// 以 intervals = [[1,3], [6,9]], newInterval = [2,5] 为例：
// 追加并按左端排序 -> [[1,3], [2,5], [6,9]]
// 放入 [1,3] -> 读入 [2,5] 与 [1,3] 重叠，末尾更新为 [1,5]
// 读入 [6,9] 与 [1,5] 断开（5 < 6），直接追加 -> 返回 [[1,5], [6,9]]
//
// 【复杂度分析】
// 时间复杂度 O(n log n)：追加后重新排序耗时 O(n log n)，合并扫描耗时 O(n)。
// 空间复杂度 O(n)：构造合并后的区间集合与排序辅助空间。
// ============================================================================

public class Solution {
    public int[][] Insert(int[][] intervals, int[] newInterval) {
        int[][] newIntervals = new int[intervals.Length + 1][];
        for (int i = 0; i < intervals.Length; ++i) {
            newIntervals[i] = intervals[i];
        }
        // 把 newInterval 附加到扩展数组末尾，统一交给 Merge 处理
        newIntervals[intervals.Length] = newInterval;
        return Merge(newIntervals);
    }

    public int[][] Merge(int[][] intervals) {
        // 按起点升序排列所有区间
        intervals = intervals.OrderBy(a => a[0]).ToArray();
        var ans = new List<int[]>();
        ans.Add(intervals[0]);
        for (int i = 1; i < intervals.Length; ++i) {
            if (ans[ans.Count - 1][1] < intervals[i][0]) {
                // 根据是否与结果列表最后一个区间重叠，决定追加还是合并右端
                ans.Add(intervals[i]);
            } else {
                ans[ans.Count - 1][1] = Math.Max(ans[ans.Count - 1][1], intervals[i][1]);
            }
        }
        return ans.ToArray();
    }
}
