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

func insert(intervals [][]int, newInterval []int) [][]int {
	merge := func(intervals [][]int) (ans [][]int) {
		// 按区间左端点升序排序
		sort.Slice(intervals, func(i, j int) bool { return intervals[i][0] < intervals[j][0] })
		ans = append(ans, intervals[0])
		for _, e := range intervals[1:] {
			// 与结果末尾区间不交叠则新增，否则原地合并右界
			if ans[len(ans)-1][1] < e[0] {
				ans = append(ans, e)
			} else {
				ans[len(ans)-1][1] = max(ans[len(ans)-1][1], e[1])
			}
		}
		return
	}
	// 将 newInterval 并入 intervals 后复用区间合并过程
	intervals = append(intervals, newInterval)
	return merge(intervals)
}