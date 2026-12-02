// ============================================================================
// 729. 我的日程安排表 I - 方法一：有序集合（红黑树 / 有序映射）
//
// 【算法思路】
// 利用有序映射存储互不重叠的半开区间 [startTime, endTime)，以结束时间 endTime 为键、开始时间 startTime 为值。
// 由于所有已预订区间互不相交且按 endTime 递增排列，新区间 [start, end) 若与已有区间重叠，必与「第一个满足 existing_end > start 的区间」重叠。
// 因此查询严格大于 startTime 的最小键（即 lower_bound(startTime + 1) 或 higher(startTime)）；若存在且其对应的 start < endTime，则发生冲突返回 false；否则插入并返回 true。
//
// 【图示推演】
// 初始有序映射 m (end -> start): {}
// 1. book(10, 20): 查找 end > 10 无结果 -> 插入 {20: 10}, 返回 true
// 2. book(15, 25): 查找 end > 15 得 [10, 20), 因 10 < 25 存在交集 [15, 20) -> 返回 false
// 3. book(20, 30): 查找 end > 20 无结果（半开区间允许端点 20 相接）-> 插入 {30: 20}, 返回 true
//
// 【复杂度分析】
// 时间复杂度 O(n log n)（单次 book 为 O(log n)），空间复杂度 O(n)，其中 n 为成功预订的日程数量。
// ============================================================================

type MyCalendar struct {
	rbt *redblacktree.Tree
}

func Constructor() MyCalendar {
	// 初始化以结束时间为键的红黑树存储不重叠日程
	return MyCalendar{
		rbt: redblacktree.NewWithIntComparator(),
	}
}

func (this *MyCalendar) Book(startTime int, endTime int) bool {
	// 查询结束时间 >= startTime + 1 的最小节点，若其起点 < endTime 则冲突
	if p, ok := this.rbt.Ceiling(startTime + 1); ok && p.Value.(int) < endTime {
		return false
	}
	// 不冲突时将新区间 (endTime -> startTime) 插入红黑树
	this.rbt.Put(endTime, startTime)
	return true
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * obj := Constructor();
 * param_1 := obj.Book(startTime,endTime);
 */
