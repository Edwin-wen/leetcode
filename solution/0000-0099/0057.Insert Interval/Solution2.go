// ============================================================================
// 57.  插入区间 - 方法二：一次遍历
//
// 【算法思路】
// 原列表 intervals 本身已按左端点升序且互不重叠，因此无需再次排序，一次线性扫描即可完成插入与合并。
// 维护待插入区间 [st, ed]（初始为 newInterval）及布尔标志 insert：遇到完全在右侧的区间（ed < s）时，若尚未插入则先放入 [st, ed] 并置位 insert，再放当前区间；遇到完全在左侧的区间（e < st）时直接放入当前区间；否则两者重叠，合并更新 st = min(st, s), ed = max(ed, e)。最后若仍未插入则补入 [st, ed]。
//
// 【图示推演】
// 以 intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8] 为例：
// [1,2]: e(2) < st(4)，完全在左 -> 写入 [1,2]
// [3,5], [6,7], [8,10]: 均与 [st,ed] 相交 -> 依次融合为 [3,8] -> [3,8] -> [3,10]
// [12,16]: ed(10) < s(12)，完全在右 -> 先写入合并后的 [3,10] (insert=true)，再写入 [12,16]
//
// 【复杂度分析】
// 时间复杂度 O(n)：仅单次线性遍历原区间列表。
// 空间复杂度 O(1)：除返回结果外仅使用常数个端点与状态变量。
// ============================================================================

func insert(intervals [][]int, newInterval []int) (ans [][]int) {
	st, ed := newInterval[0], newInterval[1]
	insert := false
	for _, interval := range intervals {
		s, e := interval[0], interval[1]
		// 遇到完全在右侧的区间时，先将聚合完成的 [st, ed] 写入答案（仅一次）
		if ed < s {
			if !insert {
				ans = append(ans, []int{st, ed})
				insert = true
			}
			ans = append(ans, interval)
		// 完全在左侧的区间保持有序直接写入
		} else if e < st {
			ans = append(ans, interval)
		} else {
			// 与当前区间相交，取并集更新 [st, ed]
			st = min(st, s)
			ed = max(ed, e)
		}
	}
	// 若合并后的新区间落在原序列最右端，遍历结束后补入
	if !insert {
		ans = append(ans, []int{st, ed})
	}
	return
}