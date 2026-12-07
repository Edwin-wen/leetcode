// ============================================================================
// 1845. 座位预约管理系统 - 方法一：优先队列（小根堆）
//
// 【题目描述】
// 请你设计一个管理 n 个座位预约的系统，座位编号从 1 到 n 。
//
// 请你实现 SeatManager 类：
//
// - SeatManager(int n) 初始化一个 SeatManager 对象，它管理从 1 到 n 编号的 n 个座位。所有座位初始都是可预约的。
//
// - int reserve() 返回可以预约座位的 最小编号 ，此座位变为不可预约。
//
// - void unreserve(int seatNumber) 将给定编号 seatNumber 对应的座位变成可以预约。
//
// 示例 1：
//
// 输入：
// ["SeatManager", "reserve", "reserve", "unreserve", "reserve", "reserve", "reserve", "reserve", "unreserve"]
// [[5], [], [], [2], [], [], [], [], [5]]
// 输出：
// [null, 1, 2, null, 2, 3, 4, 5, null]
//
// 解释：
// SeatManager seatManager = new SeatManager(5); // 初始化 SeatManager ，有 5 个座位。
// seatManager.reserve(); // 所有座位都可以预约，所以返回最小编号的座位，也就是 1 。
// seatManager.reserve(); // 可以预约的座位为 [2,3,4,5] ，返回最小编号的座位，也就是 2 。
// seatManager.unreserve(2); // 将座位 2 变为可以预约，现在可预约的座位为 [2,3,4,5] 。
// seatManager.reserve(); // 可以预约的座位为 [2,3,4,5] ，返回最小编号的座位，也就是 2 。
// seatManager.reserve(); // 可以预约的座位为 [3,4,5] ，返回最小编号的座位，也就是 3 。
// seatManager.reserve(); // 可以预约的座位为 [4,5] ，返回最小编号的座位，也就是 4 。
// seatManager.reserve(); // 唯一可以预约的是座位 5 ，所以返回 5 。
// seatManager.unreserve(5); // 将座位 5 变为可以预约，现在可预约的座位为 [5] 。
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - 1 <= seatNumber <= n
//
// - 每一次对 reserve 的调用，题目保证至少存在一个可以预约的座位。
//
// - 每一次对 unreserve 的调用，题目保证 seatNumber 在调用函数前都是被预约状态。
//
// - 对 reserve 和 unreserve 的调用 总共 不超过 10^5 次。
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