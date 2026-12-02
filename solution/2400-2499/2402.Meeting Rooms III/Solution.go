// ============================================================================
// 2402. 会议室 III - 方法一：双优先队列（小根堆）模拟
// 【算法思路】
// 将所有会议按开始时间升序排序，使用两个小根堆模拟会议室调度：idle 按房间编号维护当前空闲的会议室，busy 按 (结束时间, 房间编号) 维护正在使用中的会议室。
// 处理每场会议 [s, e) 时，先把 busy 中结束时间 <= s 的会议室归还 idle；若 idle 非空则取编号最小者并安排至时刻 e；否则取出 busy 中最早结束的会议室，将会议顺延至 原结束时间 + (e - s)。最后统计使用次数最多的最小编号房间。
// 【图示推演】
// 以 n = 2, meetings = [[0,10],[1,5],[2,7],[3,4]] 为例：
//   [0,10): idle={0,1} -> 分配 0，busy={(10,0)}, cnt=[1,0]
//   [1,5):  idle={1}   -> 分配 1，busy={(5,1),(10,0)}, cnt=[1,1]
//   [2,7):  idle={}    -> 弹出 (5,1) 顺延时长 5，busy={(10,0),(10,1)}, cnt=[1,2]
//   [3,4):  idle={}    -> 弹出 (10,0) 顺延时长 1，busy={(10,1),(11,0)}, cnt=[2,2]
//   房间 0 和 1 均举办 2 次，返回较小编号 0
// 【复杂度分析】
// 时间复杂度：O(m log m + m log n)，排序会议耗时 O(m log m)，每场会议至多进行常数次大小为 n 的堆操作。
// 空间复杂度：O(n)（不含排序栈空间），两个堆与计数数组最多存储 n 个会议室。
// ============================================================================

func mostBooked(n int, meetings [][]int) int {
	sort.Slice(meetings, func(i, j int) bool { return meetings[i][0] < meetings[j][0] })
	idle := hp{make([]int, n)}
	for i := 0; i < n; i++ {
		idle.IntSlice[i] = i
	}
	busy := hp2{}
	cnt := make([]int, n)
	for _, v := range meetings {
		s, e := v[0], v[1]
		// 释放所有结束时间不晚于 s 的会议室回空闲堆
		for len(busy) > 0 && busy[0].end <= s {
			heap.Push(&idle, heap.Pop(&busy).(pair).i)
		}
		var i int
		// 有空闲房间则直接取编号最小者
		if idle.Len() > 0 {
			i = heap.Pop(&idle).(int)
			heap.Push(&busy, pair{e, i})
		} else {
			x := heap.Pop(&busy).(pair)
			i = x.i
			// 无空闲房间则弹出最早结束的房间并顺延时长 e-s
			heap.Push(&busy, pair{x.end + e - s, i})
		}
		cnt[i]++
	}
	ans := 0
	for i, v := range cnt {
		if cnt[ans] < v {
			ans = i
		}
	}
	return ans
}

type hp struct{ sort.IntSlice }

func (h *hp) Push(v any) { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}

type pair struct{ end, i int }
type hp2 []pair

func (h hp2) Len() int { return len(h) }
func (h hp2) Less(i, j int) bool {
	a, b := h[i], h[j]
	return a.end < b.end || a.end == b.end && a.i < b.i
}
func (h hp2) Swap(i, j int) { h[i], h[j] = h[j], h[i] }
func (h *hp2) Push(v any)   { *h = append(*h, v.(pair)) }
func (h *hp2) Pop() any     { a := *h; v := a[len(a)-1]; *h = a[:len(a)-1]; return v }