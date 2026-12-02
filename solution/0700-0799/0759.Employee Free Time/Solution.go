// ============================================================================
// 759. 员工空闲时间 - 方法一：区间合并
// 【算法思路】
// 所有员工共同的空闲时间，恰好是「全体员工忙碌时间并集」之间的空隙。因此无需关心区间属于哪位员工，直接将 schedule 摊平为一个一维区间列表。
// 将所有忙碌区间按起点升序（起点相同时按终点升序）排序，然后线性扫描合并所有重叠或相接的区间。最后遍历合并后的不相交区间列表，相邻两段之间的 [a.end, b.start] 即为所有员工共同的正长度空闲时间。
// 【图示推演】
// 以 schedule = [[[1,2],[5,6]], [[1,3]], [[4,10]]] 为例：
//   1. 摊平并排序：[1,2], [1,3], [4,10], [5,6]
//   2. 区间合并  ：[1,2] 与 [1,3] 合并为 [1,3]；[4,10] 与 [5,6] 合并为 [4,10]
//   3. 提取空隙  ：[1,3] 与 [4,10] 之间得到共同空闲时间 [3, 4]。
// 【复杂度分析】
// 时间复杂度：O(N log N)，其中 N 为所有员工的工作时间区间总数，瓶颈在于排序。
// 空间复杂度：O(N)，用于存储摊平后的区间列表与合并结果。
// ============================================================================

/**
 * Definition for an Interval.
 * type Interval struct {
 *     Start int
 *     End   int
 * }
 */

func employeeFreeTime(schedule [][]*Interval) []*Interval {
	var intervals []*Interval
	// 摊平所有员工的工作时间段
	for _, e := range schedule {
		intervals = append(intervals, e...)
	}

	// 按起始时间升序排序
	sort.Slice(intervals, func(i, j int) bool {
		if intervals[i].Start == intervals[j].Start {
			return intervals[i].End < intervals[j].End
		}
		return intervals[i].Start < intervals[j].Start
	})

	merged := []*Interval{intervals[0]}
	for _, cur := range intervals[1:] {
		last := merged[len(merged)-1]
		// 合并重叠或相接的忙碌区间
		if last.End < cur.Start {
			merged = append(merged, cur)
		} else if cur.End > last.End {
			last.End = cur.End
		}
	}

	var ans []*Interval
	for i := 1; i < len(merged); i++ {
		a, b := merged[i-1], merged[i]
		// 收集相邻忙碌段之间的正长度空闲区间
		ans = append(ans, &Interval{Start: a.End, End: b.Start})
	}

	return ans
}
