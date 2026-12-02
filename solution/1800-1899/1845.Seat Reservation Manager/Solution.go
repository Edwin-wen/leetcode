// ============================================================================
// 1845. 座位预约管理系统 - 方法一：优先队列（小根堆）
//
// 【算法思路】
// 1. 使用小根堆 q 维护当前所有可预约的座位编号，初始化时将 1 到 n 全部加入小根堆。
// 2. reserve() 操作直接弹出堆顶元素，即当前编号最小的可预约座位。
// 3. unreserve(seatNumber) 操作将归还的座位编号重新压入小根堆，供后续预约。
//
// 【图示推演】
// 以 n = 5 为例：
//   初始化：q = [1, 2, 3, 4, 5]
//   reserve() -> 弹出 1，q = [2, 3, 4, 5]
//   reserve() -> 弹出 2，q = [3, 4, 5]
//   unreserve(2) -> 压入 2，q = [2, 3, 4, 5]
//   reserve() -> 弹出 2，q = [3, 4, 5]
//
// 【复杂度分析】
// - 时间复杂度：初始化 O(n) 或 O(n log n)，reserve 和 unreserve 均为 O(log n)。
// - 空间复杂度：O(n)，小根堆最多存储 n 个座位编号。
// ============================================================================

type SeatManager struct {
	q hp
}

func Constructor(n int) SeatManager {
	q := hp{}
	for i := 1; i <= n; i++ {
		// 初始化将 1..n 全部压入小根堆
		heap.Push(&q, i)
	}
	return SeatManager{q}
}

func (this *SeatManager) Reserve() int {
	// 弹出堆顶最小座位编号
	return heap.Pop(&this.q).(int)
}

func (this *SeatManager) Unreserve(seatNumber int) {
	// 将归还的座位重新压入小根堆
	heap.Push(&this.q, seatNumber)
}

type hp struct{ sort.IntSlice }

func (h hp) Less(i, j int) bool { return h.IntSlice[i] < h.IntSlice[j] }
func (h *hp) Push(v any)        { h.IntSlice = append(h.IntSlice, v.(int)) }
func (h *hp) Pop() any {
	a := h.IntSlice
	v := a[len(a)-1]
	h.IntSlice = a[:len(a)-1]
	return v
}

/**
 * Your SeatManager object will be instantiated and called as such:
 * obj := Constructor(n);
 * param_1 := obj.Reserve();
 * obj.Unreserve(seatNumber);
 */